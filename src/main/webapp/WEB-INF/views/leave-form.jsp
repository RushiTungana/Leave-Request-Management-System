
<%@ page import="com.demo.model.LeaveRequest" %>

<%
LeaveRequest leave =
    (LeaveRequest)request.getAttribute("leave");

boolean edit = leave != null;

String action = edit ? "update" : "create";
%>

<!DOCTYPE html>
<html>
<head>
    <title>Leave Application</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container">

    <h2><%=edit ? "Edit Leave Request" : "Apply for Leave"%></h2>

    <form method="post"
          action="<%=request.getContextPath()%>/leaves/<%=action%>">

        <% if(edit) { %>
            <input type="hidden" name="id"
                   value="<%=leave.getId()%>">
        <% } %>

        <label>Leave Type</label>

        <select name="leaveType" required>
            <option value="CASUAL">Casual Leave</option>
            <option value="SICK">Sick Leave</option>
            <option value="EARNED">Earned Leave</option>
            <option value="PERSONAL">Personal Leave</option>
        </select>

        <label>Start Date</label>
        <input type="date" name="startDate"
               value="<%=edit ? leave.getStartDate() : ""%>"
               required>

        <label>End Date</label>
        <input type="date" name="endDate"
               value="<%=edit ? leave.getEndDate() : ""%>"
               required>

        <label>Reason</label>

        <textarea name="reason" required><%=edit ? leave.getReason() : ""%></textarea>

        <button type="submit">
            <%=edit ? "Update Leave" : "Submit Leave"%>
        </button>

    </form>

    <a href="<%=request.getContextPath()%>/leaves/list">
        Back to Leave List
    </a>

</div>

</body>
</html>
