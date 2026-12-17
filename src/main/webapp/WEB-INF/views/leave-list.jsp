
<%@ page import="java.util.List" %>
<%@ page import="com.demo.model.LeaveRequest" %>

<%
List<LeaveRequest> leaves =
    (List<LeaveRequest>)request.getAttribute("leaves");

boolean admin = "ADMIN".equals(session.getAttribute("role"));
%>

<!DOCTYPE html>
<html>
<head>
    <title>Leave Requests</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container">

    <h2><%=admin ? "All Leave Requests" : "My Leave Requests"%></h2>

    <table border="1" cellpadding="10">

        <tr>
            <% if(admin) { %>
                <th>Employee</th>
            <% } %>
            <th>Leave Type</th>
            <th>Start Date</th>
            <th>End Date</th>
            <th>Reason</th>
            <th>Status</th>
            <th>Remarks</th>
            <th>Actions</th>
        </tr>

        <% if(leaves != null) {
            for(LeaveRequest l : leaves) { %>

            <tr>

                <% if(admin) { %>
                    <td><%=l.getEmployeeName()%></td>
                <% } %>

                <td><%=l.getLeaveType()%></td>
                <td><%=l.getStartDate()%></td>
                <td><%=l.getEndDate()%></td>
                <td><%=l.getReason()%></td>
                <td><%=l.getStatus()%></td>
                <td><%=l.getAdminRemarks()%></td>

                <td>

                    <% if(admin && "PENDING".equals(l.getStatus())) { %>

                        <form method="post"
                              action="<%=request.getContextPath()%>/leaves/approve">
                            <input type="hidden" name="id"
                                   value="<%=l.getId()%>">
                            <input name="remarks" placeholder="Remarks">
                            <button type="submit">Approve</button>
                        </form>

                        <form method="post"
                              action="<%=request.getContextPath()%>/leaves/reject">
                            <input type="hidden" name="id"
                                   value="<%=l.getId()%>">
                            <input name="remarks" placeholder="Remarks">
                            <button type="submit">Reject</button>
                        </form>

                    <% } else if(!admin && "PENDING".equals(l.getStatus())) { %>

                        <a href="<%=request.getContextPath()%>/leaves/edit?id=<%=l.getId()%>">
                            Edit
                        </a>

                        <form method="post"
                              action="<%=request.getContextPath()%>/leaves/delete">
                            <input type="hidden" name="id"
                                   value="<%=l.getId()%>">
                            <button type="submit">Delete</button>
                        </form>

                    <% } %>

                </td>

            </tr>

        <% } } %>

    </table>

    <br>

    <% if(admin) { %>
        <a href="<%=request.getContextPath()%>/leaves/dashboard">
            Back to Dashboard
        </a>
    <% } else { %>
        <a href="<%=request.getContextPath()%>/leaves/profile">
            Back to Dashboard
        </a>
    <% } %>

</div>

</body>
</html>
