
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Login - Leave Management System</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">

    <h1>Leave Management System</h1>
    <h2>Employee Login</h2>

    <% if ("1".equals(request.getParameter("registered"))) { %>
        <p style="color: green; font-weight: bold;">
            Registration successful! Please login with your credentials.
        </p>
    <% } %>

    <% if ("1".equals(request.getParameter("logout"))) { %>
        <p style="color: green; font-weight: bold;">
            You have logged out successfully.
        </p>
    <% } %>

    <% if ("1".equals(request.getParameter("error"))) { %>
        <p style="color: red; font-weight: bold;">
            Invalid email or password. Please try again.
        </p>
    <% } %>

    <% if ("1".equals(request.getParameter("sessionExpired"))) { %>
        <p style="color: red; font-weight: bold;">
            Your session has expired. Please login again.
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <label>Email</label>
        <input type="email" name="email"
               placeholder="Enter your email" required>

        <label>Password</label>
        <input type="password" name="password"
               placeholder="Enter your password" required>

        <button type="submit">Login</button>

    </form>

    <p>
        New employee?
        <a href="${pageContext.request.contextPath}/register.jsp">
            Register here
        </a>
    </p>

</div>

</body>
</html>
