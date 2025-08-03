<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pahana Edu Bookstore - Login</title>
    <link rel="stylesheet" href="css/glass-ui.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=SF+Pro+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <!-- Main Content -->
    <div class="login-container">
        <div class="container">
            <div class="row" style="min-height: 100vh; align-items: center; justify-content: center;">
                <div class="col-12" style="max-width: 520px;">
                    <!-- Login Card -->
                    <div class="glass-card glass-card-lg" style="text-align: center;">
                        <!-- Logo/Brand -->
                        <div class="brand-section mb-4">
                            <div style="width: 72px; height: 72px; margin: 0 auto 24px; background: rgba(0, 122, 255, 0.15); border-radius: 20px; display: flex; align-items: center; justify-content: center; backdrop-filter: blur(20px);">
                                <svg width="32" height="32" fill="none" stroke="rgba(0, 122, 255, 1)" viewBox="0 0 24 24" stroke-width="2">
                                    <path stroke-linecap="round" stroke-linejoin="round" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
                                </svg>
                            </div>
                            <h1 class="text-gradient" style="font-size: 32px; font-weight: 700; margin-bottom: 8px; letter-spacing: -0.02em;">
                                Pahana Edu
                            </h1>
                            <p style="color: rgba(255, 255, 255, 0.7); font-size: 16px; margin-bottom: 0; font-weight: 500;">
                                Premier Bookstore Management System
                            </p>
                        </div>

                        <!-- Error/Success Messages -->
                        <c:if test="${not empty error}">
                            <div class="alert alert-error mb-3">
                                <strong>Error:</strong> ${error}
                            </div>
                        </c:if>
                        
                        <c:if test="${not empty success}">
                            <div class="alert alert-success mb-3">
                                <strong>Success:</strong> ${success}
                            </div>
                        </c:if>

                        <!-- Login Form -->
                        <form id="loginForm" action="auth" method="post" style="text-align: left;">
                            <input type="hidden" name="action" value="login">

                            <!-- Username Field -->
                            <div class="form-group">
                                <label for="username" class="form-label">
                                    <svg width="16" height="16" fill="none" stroke="currentColor" viewBox="0 0 24 24" style="margin-right: 8px; vertical-align: -2px;">
                                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"/>
                                    </svg>
                                    Username
                                </label>
                                <input 
                                    type="text" 
                                    id="username" 
                                    name="username" 
                                    class="input-field" 
                                    placeholder="Enter your username"
                                    value="${param.username}"
                                    required
                                    autocomplete="username"
                                >
                            </div>

                            <!-- Password Field -->
                            <div class="form-group">
                                <label for="password" class="form-label">
                                    <svg width="16" height="16" fill="none" stroke="currentColor" viewBox="0 0 24 24" style="margin-right: 8px; vertical-align: -2px;">
                                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z"/>
                                    </svg>
                                    Password
                                </label>
                                <div style="position: relative;">
                                    <input 
                                        type="password" 
                                        id="password" 
                                        name="password" 
                                        class="input-field" 
                                        placeholder="Enter your password"
                                        required
                                        autocomplete="current-password"
                                        style="padding-right: 50px;"
                                    >
                                    <button 
                                        type="button" 
                                        id="togglePassword"
                                        style="position: absolute; right: 16px; top: 50%; transform: translateY(-50%); background: none; border: none; color: rgba(255, 255, 255, 0.6); cursor: pointer; padding: 8px; border-radius: 8px; transition: all 0.2s ease;"
                                        title="Toggle password visibility"
                                    >
                                        <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/>
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/>
                                        </svg>
                                    </button>
                                </div>
                            </div>

                            <!-- Remember Me -->
                            <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 32px;">
                                <label style="display: flex; align-items: center; gap: 8px; cursor: pointer; color: rgba(255, 255, 255, 0.8); font-size: 14px;">
                                    <input 
                                        type="checkbox" 
                                        id="rememberMe" 
                                        name="rememberMe"
                                        style="width: 18px; height: 18px; accent-color: var(--primary-blue-solid); border-radius: 4px;"
                                    >
                                    Remember me
                                </label>
                                <a href="#" style="color: rgba(0, 122, 255, 0.9); text-decoration: none; font-size: 14px; font-weight: 500;">
                                    Forgot password?
                                </a>
                            </div>

                            <!-- Login Button -->
                            <button 
                                type="submit" 
                                class="btn primary-button" 
                                id="loginBtn"
                                style="width: 100%; margin-bottom: 32px; font-size: 16px; font-weight: 600; height: 52px;"
                            >
                                <span id="loginText">Sign In</span>
                                <div id="loginLoading" class="loading" style="display: none;"></div>
                            </button>

                            <!-- Demo Credentials -->
                            <div class="glass-card" style="background: rgba(255, 255, 255, 0.05); border-radius: 16px; padding: 20px; text-align: center; margin-bottom: 24px;">
                                <div style="display: flex; align-items: center; justify-content: center; gap: 8px; margin-bottom: 16px;">
                                    <svg width="16" height="16" fill="none" stroke="rgba(0, 122, 255, 0.8)" viewBox="0 0 24 24">
                                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/>
                                    </svg>
                                    <span style="font-weight: 600; color: rgba(255, 255, 255, 0.8); font-size: 14px;">
                                        Demo Accounts
                                    </span>
                                </div>
                                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 12px;">
                                    <button type="button" onclick="fillCredentials('admin', 'admin123')" 
                                            class="btn secondary-button" style="padding: 12px; font-size: 13px; border-radius: 12px;">
                                        <svg width="14" height="14" fill="none" stroke="currentColor" viewBox="0 0 24 24" style="margin-right: 4px;">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z"/>
                                        </svg>
                                        Admin
                                    </button>
                                    <button type="button" onclick="fillCredentials('cashier', 'cash123')" 
                                            class="btn secondary-button" style="padding: 12px; font-size: 13px; border-radius: 12px;">
                                        <svg width="14" height="14" fill="none" stroke="currentColor" viewBox="0 0 24 24" style="margin-right: 4px;">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"/>
                                        </svg>
                                        Cashier
                                    </button>
                                </div>
                            </div>

                            <!-- Quick Access Hint -->
                            <div style="text-align: center; color: rgba(255, 255, 255, 0.5); font-size: 12px;">
                                💡 Pro tip: Press Alt+1 for Admin or Alt+2 for Cashier
                            </div>
                        </form>

                        <!-- Footer -->
                        <div style="text-align: center; margin-top: 32px; padding-top: 24px; border-top: 1px solid rgba(255, 255, 255, 0.1);">
                            <p style="color: rgba(255, 255, 255, 0.5); font-size: 13px; margin: 0;">
                                &copy; 2024 Pahana Edu Bookstore. All rights reserved.
                            </p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- JavaScript -->
    <script>
        function fillCredentials(username, password) {
            document.getElementById('username').value = username;
            document.getElementById('password').value = password;
            // Add a subtle highlight effect
            const usernameField = document.getElementById('username');
            const passwordField = document.getElementById('password');
            usernameField.style.borderColor = 'rgba(0, 122, 255, 0.5)';
            passwordField.style.borderColor = 'rgba(0, 122, 255, 0.5)';
            setTimeout(() => {
                usernameField.style.borderColor = '';
                passwordField.style.borderColor = '';
            }, 2000);
        }

        // Login form handling
        document.getElementById('loginForm').addEventListener('submit', function(e) {
            const loginBtn = document.getElementById('loginBtn');
            const loginText = document.getElementById('loginText');
            const loginLoading = document.getElementById('loginLoading');
            
            // Show loading state
            loginText.style.display = 'none';
            loginLoading.style.display = 'inline-block';
            loginBtn.disabled = true;
            
            // Re-enable after a delay if form validation fails
            setTimeout(() => {
                loginText.style.display = 'inline';
                loginLoading.style.display = 'none';
                loginBtn.disabled = false;
            }, 5000);
        });
        
        // Password toggle with smooth animation
        document.getElementById('togglePassword').addEventListener('click', function() {
            const passwordField = document.getElementById('password');
            const isPassword = passwordField.type === 'password';
            passwordField.type = isPassword ? 'text' : 'password';
            
            // Update icon with smooth transition
            this.style.opacity = '0.5';
            setTimeout(() => {
                this.innerHTML = isPassword 
                    ? '<svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.878 9.878L3 3m6.878 6.878L21 21"/></svg>'
                    : '<svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>';
                this.style.opacity = '1';
            }, 150);
        });
        
        // Keyboard shortcuts for demo accounts
        document.addEventListener('keydown', function(e) {
            if (e.altKey && e.key === '1') {
                fillCredentials('admin', 'admin123');
                e.preventDefault();
            } else if (e.altKey && e.key === '2') {
                fillCredentials('cashier', 'cash123');
                e.preventDefault();
            }
        });
        
        // Enhanced input focus effects
        document.querySelectorAll('.input-field').forEach(field => {
            field.addEventListener('focus', function() {
                this.style.borderColor = 'rgba(0, 122, 255, 0.6)';
            });
            
            field.addEventListener('blur', function() {
                this.style.borderColor = 'rgba(255, 255, 255, 0.1)';
            });
        });
        
        // Auto-focus username field
        document.getElementById('username').focus();
    </script>
</body>
</html>