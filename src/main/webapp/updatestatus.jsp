<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.project.model.Complaints"%>

<%
List<Complaints> list =
    (List<Complaints>) request.getAttribute("assignedComplaints");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Assigned Work</title>

</head>

<body>

<h1>Assigned Work</h1>

<hr>

<%

if(list == null || list.isEmpty()) {

%>

    <h3>No work assigned to you :(</h3>

<%

}
else {

%>

<table border="1" cellpadding="10">

<tr>

    <th>Complaint ID</th>
    <th>User ID</th>
    <th>Zone</th>
    <th>Problem</th>
    <th>Location</th>
    <th>Status</th>
    <th>Time</th>
    <th>Action</th>

</tr>

<%

for(Complaints cmp : list) {

%>

<tr>

    <td>
        <%= cmp.getComplaint_id() %>
    </td>

    <td>
        <%= cmp.getUser_id() %>
    </td>

    <td>
        <%= cmp.getZone_type() %>
    </td>

    <td>
        <%= cmp.getSub_type() %>
    </td>

    <td>
        <%= cmp.getLocation() %>
    </td>

    <td>
        <%= cmp.getStatus() %>
    </td>

    <td>
        <%= cmp.getCreated_at() %>
    </td>

    <td>

        <!-- VIEW COMPLAINT -->

        <a href="ViewServlet?complaint_id=<%=cmp.getComplaint_id()%>">
            View
        </a>

        <br><br>

        <!-- UPDATE STATUS -->

        <form action="UpdateStatusServlet" method="post">

            <input type="hidden"
                   name="complaint_id"
                   value="<%=cmp.getComplaint_id()%>">

            <select name="status">

                <option value="Open"
                    <%= "Open".equals(cmp.getStatus()) ? "selected" : "" %>>
                    Open
                </option>

                <option value="In Progress"
                    <%= "In Progress".equals(cmp.getStatus()) ? "selected" : "" %>>
                    In Progress
                </option>

                <option value="Resolved"
                    <%= "Resolved".equals(cmp.getStatus()) ? "selected" : "" %>>
                    Resolved
                </option>

            </select>

            <br><br>

            <button type="submit">
                Update Status
            </button>

        </form>

    </td>

</tr>

<%

}

%>

</table>

<%

}

%>

<br>

<a href="techniciandashboard.jsp?page=home">
    <button>Back</button>
</a>

</body>

</html>