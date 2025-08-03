package com.pahana.models;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * User model for system authentication
 * Design Patterns Used:
 * - Factory Pattern: UserFactory for creating different types of users
 * - Strategy Pattern: Different user roles with different permissions
 * - Builder Pattern: For flexible user creation
 */
public class User {
    private String userId;
    private String username;
    private String passwordHash;
    private String fullName;
    private String email;
    private UserRole role;
    private boolean isActive;
    private LocalDateTime lastLogin;
    private LocalDateTime createdDate;
    private int failedLoginAttempts;
    private boolean isLocked;
    
    public enum UserRole {
        ADMIN("Administrator", new String[]{"ALL"}),
        MANAGER("Manager", new String[]{"CUSTOMER_MGMT", "INVENTORY_MGMT", "REPORTS", "POS"}),
        CASHIER("Cashier", new String[]{"POS", "CUSTOMER_VIEW"});
        
        private final String displayName;
        private final String[] permissions;
        
        UserRole(String displayName, String[] permissions) {
            this.displayName = displayName;
            this.permissions = permissions;
        }
        
        public String getDisplayName() { return displayName; }
        public String[] getPermissions() { return permissions; }
        
        public boolean hasPermission(String permission) {
            if (this == ADMIN) return true;
            for (String perm : permissions) {
                if (perm.equals(permission)) return true;
            }
            return false;
        }
    }
    
    private User(Builder builder) {
        this.userId = builder.userId;
        this.username = builder.username;
        this.passwordHash = builder.passwordHash;
        this.fullName = builder.fullName;
        this.email = builder.email;
        this.role = builder.role;
        this.isActive = true;
        this.createdDate = LocalDateTime.now();
        this.failedLoginAttempts = 0;
        this.isLocked = false;
    }
    
    // Builder Pattern Implementation
    public static class Builder {
        private String userId;
        private String username;
        private String passwordHash;
        private String fullName;
        private String email;
        private UserRole role = UserRole.CASHIER;
        
        public Builder setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        
        public Builder setCredentials(String username, String passwordHash) {
            this.username = username;
            this.passwordHash = passwordHash;
            return this;
        }
        
        public Builder setPersonalInfo(String fullName, String email) {
            this.fullName = fullName;
            this.email = email;
            return this;
        }
        
        public Builder setRole(UserRole role) {
            this.role = role;
            return this;
        }
        
        public User build() {
            Objects.requireNonNull(userId, "User ID cannot be null");
            Objects.requireNonNull(username, "Username cannot be null");
            Objects.requireNonNull(passwordHash, "Password hash cannot be null");
            return new User(this);
        }
    }
    
    // Factory Pattern Implementation
    public static class UserFactory {
        public static User createAdmin(String userId, String username, String passwordHash, String fullName) {
            return new Builder()
                .setUserId(userId)
                .setCredentials(username, passwordHash)
                .setPersonalInfo(fullName, null)
                .setRole(UserRole.ADMIN)
                .build();
        }
        
        public static User createCashier(String userId, String username, String passwordHash, String fullName) {
            return new Builder()
                .setUserId(userId)
                .setCredentials(username, passwordHash)
                .setPersonalInfo(fullName, null)
                .setRole(UserRole.CASHIER)
                .build();
        }
    }
    
    // Getters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public UserRole getRole() { return role; }
    public boolean isActive() { return isActive; }
    public LocalDateTime getLastLogin() { return lastLogin; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public int getFailedLoginAttempts() { return failedLoginAttempts; }
    public boolean isLocked() { return isLocked; }
    
    // Business Logic Methods
    public void recordSuccessfulLogin() {
        this.lastLogin = LocalDateTime.now();
        this.failedLoginAttempts = 0;
        this.isLocked = false;
    }
    
    public void recordFailedLogin() {
        this.failedLoginAttempts++;
        if (this.failedLoginAttempts >= 5) {
            this.isLocked = true;
        }
    }
    
    public void unlock() {
        this.isLocked = false;
        this.failedLoginAttempts = 0;
    }
    
    public void deactivate() {
        this.isActive = false;
    }
    
    public void setActive(boolean active) {
        this.isActive = active;
    }
    
    public boolean hasPermission(String permission) {
        return this.role.hasPermission(permission);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return Objects.equals(userId, user.userId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}