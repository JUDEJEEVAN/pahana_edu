<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Pahana Edu Bookstore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/glass-ui.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar">
        <div style="display: flex; align-items: center; width: 100%;">
            <a href="#" class="navbar-brand">
                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24" style="margin-right: 8px; vertical-align: -3px;">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
                </svg>
                Pahana Edu
            </a>
            
            <ul class="navbar-nav">
                <li><a href="dashboard" class="nav-link" style="color: var(--primary-blue-solid); background: rgba(0, 122, 255, 0.15);">Dashboard</a></li>
                <li><a href="customers" class="nav-link">Customers</a></li>
                <li><a href="inventory" class="nav-link">Inventory</a></li>
                <li><a href="pos" class="nav-link">Point of Sale</a></li>
                <li><a href="reports" class="nav-link">Reports</a></li>
                <li><a href="help" class="nav-link">Help</a></li>
            </ul>
            
            <!-- User Menu -->
            <div style="margin-left: 24px; display: flex; align-items: center; gap: 12px;">
                <div style="text-align: right;">
                    <div style="font-weight: 600; color: white; font-size: 14px;">
                        ${currentUser.fullName}
                    </div>
                    <div style="font-size: 12px; color: rgba(255, 255, 255, 0.7);">
                        ${currentUser.role.displayName}
                    </div>
                </div>
                <div style="width: 36px; height: 36px; background: var(--primary-blue-solid); border-radius: 10px; display: flex; align-items: center; justify-content: center; color: white; font-weight: 600; font-size: 14px;">
                    ${currentUser.fullName.substring(0,1).toUpperCase()}
                </div>
                <a href="logout" class="btn secondary-button" style="padding: 6px 12px; font-size: 13px;">
                    Logout
                </a>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div style="margin-top: 90px; padding: 20px;">
        <div class="container">
            <!-- Welcome Section -->
            <div class="row mb-4">
                <div class="col-12">
                    <div style="margin-bottom: 32px;">
                        <h1 style="font-size: 32px; font-weight: 700; margin-bottom: 8px; color: white; letter-spacing: -0.02em;">
                            Welcome back, ${currentUser.fullName}
                        </h1>
                        <p style="font-size: 16px; color: rgba(255, 255, 255, 0.7); margin: 0;">
                            Here's what's happening with your bookstore today.
                        </p>
                    </div>
                </div>
            </div>

            <!-- Statistics Cards -->
            <div class="row mb-5">
                <div class="col-12 col-md-3">
                    <div class="glass-card glass-card-md" style="text-align: left;">
                        <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 16px;">
                            <div style="width: 48px; height: 48px; background: rgba(16, 185, 129, 0.1); border-radius: 12px; display: flex; align-items: center; justify-content: center;">
                                <svg width="24" height="24" fill="none" stroke="#10b981" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z"/>
                                </svg>
                            </div>
                        </div>
                        <h3 style="font-size: 28px; font-weight: 700; color: white; margin-bottom: 4px;">
                            <fmt:formatNumber value="${totalCustomers}" pattern="#,###"/>
                        </h3>
                        <p style="color: rgba(255, 255, 255, 0.7); margin: 0; font-size: 14px; font-weight: 500;">Total Customers</p>
                        <div style="margin-top: 12px;">
                            <span style="background: rgba(16, 185, 129, 0.1); color: #059669; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                ${activeCustomers} Active
                            </span>
                        </div>
                    </div>
                </div>
                
                <div class="col-12 col-md-3">
                    <div class="glass-card glass-card-md" style="text-align: left;">
                        <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 16px;">
                            <div style="width: 48px; height: 48px; background: rgba(99, 102, 241, 0.1); border-radius: 12px; display: flex; align-items: center; justify-content: center;">
                                <svg width="24" height="24" fill="none" stroke="#6366f1" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
                                </svg>
                            </div>
                        </div>
                        <h3 style="font-size: 28px; font-weight: 700; color: white; margin-bottom: 4px;">
                            <fmt:formatNumber value="${totalBooks}" pattern="#,###"/>
                        </h3>
                        <p style="color: rgba(255, 255, 255, 0.7); margin: 0; font-size: 14px; font-weight: 500;">Books in Stock</p>
                        <div style="margin-top: 12px;">
                            <span style="background: rgba(99, 102, 241, 0.1); color: #6366f1; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                ${lowStockItems} Low Stock
                            </span>
                        </div>
                    </div>
                </div>
                
                <div class="col-12 col-md-3">
                    <div class="glass-card glass-card-md" style="text-align: left;">
                        <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 16px;">
                            <div style="width: 48px; height: 48px; background: rgba(245, 158, 11, 0.1); border-radius: 12px; display: flex; align-items: center; justify-content: center;">
                                <svg width="24" height="24" fill="none" stroke="#f59e0b" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
                                </svg>
                            </div>
                        </div>
                        <h3 style="font-size: 28px; font-weight: 700; color: white; margin-bottom: 4px;">
                            Rs. <fmt:formatNumber value="${todaysSales}" pattern="#,##0.00"/>
                        </h3>
                        <p style="color: rgba(255, 255, 255, 0.7); margin: 0; font-size: 14px; font-weight: 500;">Today's Sales</p>
                        <div style="margin-top: 12px;">
                            <span style="background: rgba(245, 158, 11, 0.1); color: #f59e0b; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                +12% vs yesterday
                            </span>
                        </div>
                    </div>
                </div>
                
                <div class="col-12 col-md-3">
                    <div class="glass-card glass-card-md" style="text-align: left;">
                        <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 16px;">
                            <div style="width: 48px; height: 48px; background: rgba(139, 92, 246, 0.1); border-radius: 12px; display: flex; align-items: center; justify-content: center;">
                                <svg width="24" height="24" fill="none" stroke="#8b5cf6" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"/>
                                </svg>
                            </div>
                        </div>
                        <h3 style="font-size: 28px; font-weight: 700; color: white; margin-bottom: 4px;">
                            Rs. <fmt:formatNumber value="${monthlyRevenue}" pattern="#,##0.00"/>
                        </h3>
                        <p style="color: rgba(255, 255, 255, 0.7); margin: 0; font-size: 14px; font-weight: 500;">Monthly Revenue</p>
                        <div style="margin-top: 12px;">
                            <span style="background: rgba(139, 92, 246, 0.1); color: #8b5cf6; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                Target: Rs. 50,000
                            </span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Quick Actions -->
            <div class="row mb-5">
                <div class="col-12">
                    <div class="glass-card glass-card-md">
                        <h2 style="color: white; margin-bottom: 20px; font-size: 18px; font-weight: 600;">
                            Quick Actions
                        </h2>
                        <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(140px, 1fr)); gap: 12px;">
                            <a href="customers?action=add" class="btn secondary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18 9v3m0 0v3m0-3h3m-3 0h-3m-2-5a4 4 0 11-8 0 4 4 0 018 0zM3 20a6 6 0 0112 0v1H3v-1z"/>
                                </svg>
                                <span>Add Customer</span>
                            </a>
                            <a href="inventory?action=add" class="btn secondary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
                                </svg>
                                <span>Add Book</span>
                            </a>
                            <a href="pos" class="btn primary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4m0 0L7 13m0 0l-2.293 2.293c-.63.63-.184 1.707.707 1.707H19M17 17v2a2 2 0 01-2 2H9a2 2 0 01-2-2v-2m8 0V9a2 2 0 00-2-2H9a2 2 0 00-2 2v8.001"/>
                                </svg>
                                <span>New Sale</span>
                            </a>
                            <a href="reports" class="btn secondary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"/>
                                </svg>
                                <span>View Reports</span>
                            </a>
                            <a href="customers" class="btn secondary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z"/>
                                </svg>
                                <span>Customers</span>
                            </a>
                            <a href="inventory" class="btn secondary-button" style="height: 64px; flex-direction: column; gap: 6px; text-decoration: none; font-size: 13px;">
                                <svg width="20" height="20" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
                                </svg>
                                <span>Inventory</span>
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Recent Activity & System Status -->
            <div class="row">
                <div class="col-12 col-md-8">
                    <div class="glass-card glass-card-md">
                        <h2 style="color: white; margin-bottom: 20px; font-size: 18px; font-weight: 600;">
                            Recent Activity
                        </h2>
                        
                        <div style="space-y: 12px;">
                            <div style="display: flex; align-items: center; gap: 12px; padding: 12px; background: rgba(255, 255, 255, 0.05); border-radius: 10px; margin-bottom: 12px;">
                                <div style="width: 36px; height: 36px; background: rgba(16, 185, 129, 0.1); border-radius: 8px; display: flex; align-items: center; justify-content: center;">
                                    <svg width="18" height="18" fill="none" stroke="#10b981" viewBox="0 0 24 24">
                                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"/>
                                    </svg>
                                </div>
                                <div style="flex: 1;">
                                    <p style="margin: 0; font-weight: 600; color: white; font-size: 14px;">System initialized successfully</p>
                                    <p style="margin: 0; font-size: 13px; color: rgba(255, 255, 255, 0.7);">Welcome to Pahana Edu Bookstore</p>
                                </div>
                                <div style="font-size: 12px; color: rgba(255, 255, 255, 0.5);">Just now</div>
                            </div>
                            
                            <div style="display: flex; align-items: center; gap: 12px; padding: 12px; background: rgba(255, 255, 255, 0.05); border-radius: 10px; margin-bottom: 12px;">
                                <div style="width: 36px; height: 36px; background: rgba(99, 102, 241, 0.1); border-radius: 8px; display: flex; align-items: center; justify-content: center;">
                                    <svg width="18" height="18" fill="none" stroke="#6366f1" viewBox="0 0 24 24">
                                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/>
                                    </svg>
                                </div>
                                <div style="flex: 1;">
                                    <p style="margin: 0; font-weight: 600; color: white; font-size: 14px;">Demo data available</p>
                                    <p style="margin: 0; font-size: 13px; color: rgba(255, 255, 255, 0.7);">Start exploring system features</p>
                                </div>
                                <div style="font-size: 12px; color: rgba(255, 255, 255, 0.5);">2 min ago</div>
                            </div>
                        </div>
                    </div>
                </div>
                
                <div class="col-12 col-md-4">
                    <div class="glass-card glass-card-md">
                        <h2 style="color: white; margin-bottom: 20px; font-size: 18px; font-weight: 600;">
                            System Status
                        </h2>
                        
                        <div style="space-y: 12px;">
                            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;">
                                <span style="color: rgba(255, 255, 255, 0.7); font-size: 14px;">Database</span>
                                <span style="background: rgba(16, 185, 129, 0.1); color: #059669; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                    Online
                                </span>
                            </div>
                            
                            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;">
                                <span style="color: rgba(255, 255, 255, 0.7); font-size: 14px;">Authentication</span>
                                <span style="background: rgba(16, 185, 129, 0.1); color: #059669; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                    Active
                                </span>
                            </div>
                            
                            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                                <span style="color: rgba(255, 255, 255, 0.7); font-size: 14px;">Backup</span>
                                <span style="background: rgba(16, 185, 129, 0.1); color: #059669; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600;">
                                    Up to Date
                                </span>
                            </div>
                            
                            <div style="text-align: center; padding-top: 16px; border-top: 1px solid rgba(0, 0, 0, 0.04);">
                                <p style="color: rgba(255, 255, 255, 0.7); font-size: 13px; margin-bottom: 12px;">
                                    Last backup: Today, 12:00 PM
                                </p>
                                <button class="btn secondary-button" style="font-size: 13px; width: 100%;">
                                    Backup Now
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- JavaScript -->
    <script>
        // Clean minimal interactions only
        document.addEventListener('DOMContentLoaded', function() {
            // No animations or particles - just clean functionality
        });
    </script>
</body>
</html>