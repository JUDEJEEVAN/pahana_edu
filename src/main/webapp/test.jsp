<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>JSP Test - Pahana Edu</title>
    <link rel="stylesheet" href="css/glass-ui.css">
</head>
<body>
    <div style="display: flex; align-items: center; justify-content: center; min-height: 100vh;">
        <div class="glass-card glass-card-lg" style="text-align: center; max-width: 500px;">
            <div style="width: 80px; height: 80px; margin: 0 auto 16px; background: linear-gradient(135deg, #10B981 0%, #059669 100%); border-radius: 20px; display: flex; align-items: center; justify-content: center;">
                <span style="font-size: 32px;">✅</span>
            </div>
            <h1 class="text-gradient" style="font-size: 32px; font-weight: 700; margin-bottom: 16px;">
                JSP Working!
            </h1>
            <p style="color: var(--text-secondary); margin-bottom: 24px;">
                Server time: <%= new java.util.Date() %>
            </p>
            <a href="index.jsp" class="btn primary-button">
                Go to Login Page
            </a>
        </div>
    </div>
</body>
</html>