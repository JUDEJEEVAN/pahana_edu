package com.pahana.services;

import com.pahana.models.User;
import com.pahana.utils.JsonDataManager;
import com.pahana.utils.PasswordUtil;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Optional;

/**
 * Authentication Service implementing Service Layer Pattern
 * Design Patterns Used:
 * - Singleton Pattern: Single instance for consistency
 * - Service Layer Pattern: Business logic encapsulation
 * - Repository Pattern: Data access abstraction
 */
public class AuthService {
    private static final String USERS_FILE = "users.json";
    private final JsonDataManager dataManager;
    private static volatile AuthService instance;
    
    private AuthService() {
        this.dataManager = JsonDataManager.getInstance();
    }
    
    public static AuthService getInstance() {
        if (instance == null) {
            synchronized (AuthService.class) {
                if (instance == null) {
                    instance = new AuthService();
                }
            }
        }
        return instance;
    }
    
    /**
     * Authenticate user with username and password
     */
    public LoginResult authenticateUser(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return LoginResult.failure("Username is required");
        }
        
        if (password == null || password.trim().isEmpty()) {
            return LoginResult.failure("Password is required");
        }
        
        Optional<User> userOpt = getUserByUsername(username.trim());
        
        if (userOpt.isEmpty()) {
            return LoginResult.failure("Invalid username or password");
        }
        
        User user = userOpt.get();
        
        // Check if user is active
        if (!user.isActive()) {
            return LoginResult.failure("Account is deactivated. Please contact administrator.");
        }
        
        // Check if user is locked
        if (user.isLocked()) {
            return LoginResult.failure("Account is locked due to too many failed login attempts. Please contact administrator.");
        }
        
        // Verify password
        if (!PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            user.recordFailedLogin();
            updateUser(user);
            
            int attemptsLeft = 5 - user.getFailedLoginAttempts();
            if (attemptsLeft <= 0) {
                return LoginResult.failure("Account locked due to too many failed attempts. Please contact administrator.");
            } else {
                return LoginResult.failure("Invalid username or password. " + attemptsLeft + " attempts remaining.");
            }
        }
        
        // Successful login
        user.recordSuccessfulLogin();
        updateUser(user);
        
        return LoginResult.success(user);
    }
    
    /**
     * Create new user
     */
    public ServiceResult<User> createUser(User user) {
        if (userExists(user.getUsername())) {
            return ServiceResult.error("Username already exists");
        }
        
        List<User> users = getAllUsers();
        users.add(user);
        
        if (dataManager.saveData(USERS_FILE, users)) {
            return ServiceResult.success(user, "User created successfully");
        } else {
            return ServiceResult.error("Failed to save user data");
        }
    }
    
    /**
     * Update existing user
     */
    public ServiceResult<User> updateUser(User user) {
        List<User> users = getAllUsers();
        
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(user.getUserId())) {
                users.set(i, user);
                
                if (dataManager.saveData(USERS_FILE, users)) {
                    return ServiceResult.success(user, "User updated successfully");
                } else {
                    return ServiceResult.error("Failed to update user data");
                }
            }
        }
        
        return ServiceResult.error("User not found");
    }
    
    /**
     * Check if username exists
     */
    public boolean userExists(String username) {
        return getUserByUsername(username).isPresent();
    }
    
    /**
     * Get user by username
     */
    public Optional<User> getUserByUsername(String username) {
        return getAllUsers().stream()
            .filter(user -> user.getUsername().equalsIgnoreCase(username))
            .findFirst();
    }
    
    /**
     * Get user by ID
     */
    public Optional<User> getUserById(String userId) {
        return getAllUsers().stream()
            .filter(user -> user.getUserId().equals(userId))
            .findFirst();
    }
    
    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        Type listType = new TypeToken<List<User>>(){}.getType();
        return dataManager.loadData(USERS_FILE, listType);
    }
    
    /**
     * Change user password
     */
    public ServiceResult<Void> changePassword(String userId, String currentPassword, String newPassword) {
        Optional<User> userOpt = getUserById(userId);
        
        if (userOpt.isEmpty()) {
            return ServiceResult.error("User not found");
        }
        
        User user = userOpt.get();
        
        // Verify current password
        if (!PasswordUtil.verifyPassword(currentPassword, user.getPasswordHash())) {
            return ServiceResult.error("Current password is incorrect");
        }
        
        // Validate new password
        PasswordUtil.PasswordStrength strength = PasswordUtil.checkPasswordStrength(newPassword);
        if (strength == PasswordUtil.PasswordStrength.WEAK) {
            return ServiceResult.error("Password is too weak. " + strength.getDescription());
        }
        
        // Update password
        User updatedUser = new User.Builder()
            .setUserId(user.getUserId())
            .setCredentials(user.getUsername(), PasswordUtil.hashPassword(newPassword))
            .setPersonalInfo(user.getFullName(), user.getEmail())
            .setRole(user.getRole())
            .build();
        
        // Copy other properties
        updatedUser.setActive(user.isActive());
        if (user.getLastLogin() != null) {
            // Note: This is a simplified approach. In a real implementation,
            // we would need proper setters or a more sophisticated update mechanism
        }
        
        ServiceResult<User> updateResult = updateUser(updatedUser);
        if (updateResult.isSuccess()) {
            return ServiceResult.success(null, "Password changed successfully");
        } else {
            return ServiceResult.error(updateResult.getErrorMessage());
        }
    }
    
    /**
     * Unlock user account
     */
    public ServiceResult<Void> unlockUser(String userId) {
        Optional<User> userOpt = getUserById(userId);
        
        if (userOpt.isEmpty()) {
            return ServiceResult.error("User not found");
        }
        
        User user = userOpt.get();
        user.unlock();
        
        ServiceResult<User> updateResult = updateUser(user);
        if (updateResult.isSuccess()) {
            return ServiceResult.success(null, "User account unlocked successfully");
        } else {
            return ServiceResult.error(updateResult.getErrorMessage());
        }
    }
    
    /**
     * Login result wrapper class
     */
    public static class LoginResult {
        private final boolean success;
        private final User user;
        private final String errorMessage;
        
        private LoginResult(boolean success, User user, String errorMessage) {
            this.success = success;
            this.user = user;
            this.errorMessage = errorMessage;
        }
        
        public static LoginResult success(User user) {
            return new LoginResult(true, user, null);
        }
        
        public static LoginResult failure(String errorMessage) {
            return new LoginResult(false, null, errorMessage);
        }
        
        public boolean isSuccess() { return success; }
        public User getUser() { return user; }
        public String getErrorMessage() { return errorMessage; }
    }
    
    /**
     * Service result wrapper class
     */
    public static class ServiceResult<T> {
        private final boolean success;
        private final T data;
        private final String message;
        private final String errorMessage;
        
        private ServiceResult(boolean success, T data, String message, String errorMessage) {
            this.success = success;
            this.data = data;
            this.message = message;
            this.errorMessage = errorMessage;
        }
        
        public static <T> ServiceResult<T> success(T data, String message) {
            return new ServiceResult<>(true, data, message, null);
        }
        
        public static <T> ServiceResult<T> error(String errorMessage) {
            return new ServiceResult<>(false, null, null, errorMessage);
        }
        
        public boolean isSuccess() { return success; }
        public T getData() { return data; }
        public String getMessage() { return message; }
        public String getErrorMessage() { return errorMessage; }
    }
}