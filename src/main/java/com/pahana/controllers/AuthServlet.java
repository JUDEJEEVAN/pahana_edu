package com.pahana.controllers;

import com.pahana.models.User;
import com.pahana.services.AuthService;
import com.pahana.utils.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Authentication Controller implementing MVC Pattern
 * Design Patterns Used:
 * - MVC Pattern: Controller handling user authentication
 * - Front Controller: Single entry point for auth operations
 * - Session Facade: Simplified session management interface
 */
@WebServlet(name = "AuthServlet", urlPatterns = {"/auth", "/login", "/logout"})
public class AuthServlet extends HttpServlet {
    
    private AuthService authService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        this.authService = AuthService.getInstance();
        
        // Initialize demo users if not exists
        initializeDemoUsers();
    }
    
    private void initializeDemoUsers() {
        try {
            System.out.println("DEBUG: Initializing demo users...");
            
            // Create demo admin user
            if (!authService.userExists("admin")) {
                System.out.println("DEBUG: Creating admin user");
                User admin = User.UserFactory.createAdmin(
                    "USER001", 
                    "admin", 
                    PasswordUtil.hashPassword("admin123"), 
                    "System Administrator"
                );
                authService.createUser(admin);
                System.out.println("DEBUG: Admin user created");
            } else {
                System.out.println("DEBUG: Admin user already exists");
            }
            
            // Create demo cashier user
            if (!authService.userExists("cashier")) {
                System.out.println("DEBUG: Creating cashier user");
                User cashier = User.UserFactory.createCashier(
                    "USER002", 
                    "cashier", 
                    PasswordUtil.hashPassword("cash123"), 
                    "Demo Cashier"
                );
                authService.createUser(cashier);
                System.out.println("DEBUG: Cashier user created");
            } else {
                System.out.println("DEBUG: Cashier user already exists");
            }
        } catch (Exception e) {
            System.err.println("Error initializing demo users: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = getAction(request);
        
        switch (action) {
            case "logout":
                handleLogout(request, response);
                break;
            case "login":
            default:
                forwardToLogin(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = getAction(request);
        
        switch (action) {
            case "login":
                handleLogin(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
                break;
        }
    }
    
    private String getAction(HttpServletRequest request) {
        String action = request.getParameter("action");
        if (action == null) {
            String path = request.getServletPath();
            if (path.endsWith("logout")) {
                action = "logout";
            } else {
                action = "login";
            }
        }
        return action;
    }
    
    private void handleLogin(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        boolean rememberMe = request.getParameter("rememberMe") != null;
        
        // Validation
        if (username == null || username.trim().isEmpty()) {
            request.setAttribute("error", "Username is required");
            forwardToLogin(request, response);
            return;
        }
        
        if (password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Password is required");
            forwardToLogin(request, response);
            return;
        }
        
        // Authenticate user
        System.out.println("DEBUG: Attempting to authenticate user: " + username);
        AuthService.LoginResult loginResult = authService.authenticateUser(username.trim(), password);
        System.out.println("DEBUG: Authentication result: " + loginResult.isSuccess());
        
        if (loginResult.isSuccess()) {
            User user = loginResult.getUser();
            
            // Create session
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("userRole", user.getRole().name());
            session.setAttribute("fullName", user.getFullName());
            
            // Set session timeout (30 minutes)
            session.setMaxInactiveInterval(30 * 60);
            
            // Handle remember me (extend session for 7 days)
            if (rememberMe) {
                session.setMaxInactiveInterval(7 * 24 * 60 * 60);
            }
            
            // Log successful login
            System.out.println("User logged in: " + username + " [" + user.getRole() + "]");
            
            // Redirect to dashboard
            response.sendRedirect(request.getContextPath() + "/dashboard");
            
        } else {
            System.out.println("DEBUG: Login failed: " + loginResult.getErrorMessage());
            request.setAttribute("error", loginResult.getErrorMessage());
            request.setAttribute("username", username); // Preserve username
            forwardToLogin(request, response);
        }
    }
    
    private void handleLogout(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            String username = (String) session.getAttribute("username");
            session.invalidate();
            
            // Log successful logout
            if (username != null) {
                System.out.println("User logged out: " + username);
            }
        }
        
        request.setAttribute("success", "You have been successfully logged out");
        forwardToLogin(request, response);
    }
    
    private void forwardToLogin(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.html").forward(request, response);
    }
    
    /**
     * Utility method to check if user is authenticated
     */
    public static boolean isAuthenticated(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("user") != null;
    }
    
    /**
     * Utility method to get current user from session
     */
    public static User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            return (User) session.getAttribute("user");
        }
        return null;
    }
    
    /**
     * Utility method to check if user has specific permission
     */
    public static boolean hasPermission(HttpServletRequest request, String permission) {
        User user = getCurrentUser(request);
        return user != null && user.hasPermission(permission);
    }
}