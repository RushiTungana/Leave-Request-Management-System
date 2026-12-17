
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Dashboard</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container">

    <h2>Employee Dashboard</h2>

    <h3>
        Welcome, <%=session.getAttribute("fullname")%>
    </h3>

    <p>Email: <%=session.getAttribute("email")%></p>

    <a href="<%=request.getContextPath()%>/leaves/new">
        Apply for Leave
    </a>

    <br><br>

    <a href="<%=request.getContextPath()%>/leaves/list">
        My Leave Requests
    </a>

    <form action="<%=request.getContextPath()%>/logout"
          method="post">
        <button type="submit">Logout</button>
    </form>

</div>

</body>
</html>
