
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Registration</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">

    <h2>Employee Registration</h2>

    <% if(request.getAttribute("error") != null) { %>
        <p class="error">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <form action="register" method="post">

        <label>Full Name</label>
        <input type="text" name="fullname" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Password</label>
        <input type="password" name="password" minlength="8" required>

        <label>Contact</label>
        <input type="text" name="contact">

        <label>Department</label>
        <select name="department" required>
            <option value="">Select Department</option>
            <option>IT</option>
            <option>HR</option>
            <option>Finance</option>
            <option>Marketing</option>
            <option>Operations</option>
        </select>

        <button type="submit">Register</button>

    </form>

    <p>
        Already registered?
        <a href="login.jsp">Login</a>
    </p>

</div>

</body>
</html>
