
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">

    <h2>Leave Management System</h2>
    <h3>Employee Login</h3>

    <% if(request.getAttribute("error") != null) { %>
        <p class="error">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <% if("1".equals(request.getParameter("registered"))) { %>
        <p class="success">Registration successful. Please login.</p>
    <% } %>

    <form action="login" method="post">

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Password</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>

    </form>

    <p>
        New employee?
        <a href="register.jsp">Register here</a>
    </p>

</div>

</body>
</html>
