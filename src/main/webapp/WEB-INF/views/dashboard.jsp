
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container">

    <h2>Admin Dashboard</h2>

    <p>
        Welcome, <%=session.getAttribute("fullname")%>
    </p>

    <h3>Leave Statistics</h3>

    <p>Total Leave Requests:
       <%=request.getAttribute("totalLeaves")%>
    </p>

    <p>Pending Requests:
       <%=request.getAttribute("pendingLeaves")%>
    </p>

    <a href="<%=request.getContextPath()%>/leaves/list">
        View All Leave Requests
    </a>

    <form action="<%=request.getContextPath()%>/logout"
          method="post">
        <button type="submit">Logout</button>
    </form>

</div>

</body>
</html>
