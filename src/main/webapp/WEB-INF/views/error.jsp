
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
</head>
<body>

    <h2>Something went wrong!</h2>

    <p><%=request.getAttribute("error")%></p>

    <a href="<%=request.getContextPath()%>/login.jsp">
        Back to Login
    </a>

</body>
</html>
