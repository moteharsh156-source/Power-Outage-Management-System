<%@ page import="java.util.List"%>
<%@ page import="com.project.model.Complaint"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint Management</title>
</head>
<body>

<h1>Complaint Management</h1>

<hr>
<table border="1" cellpadding="10">

<tr>
<th>ID</th>
<th>Citizen ID</th>
<th>Zone</th>
<th>Sub Type</th>
<th>Location</th>
<th>Status</th>
<th>Date</th>
</tr>

<%
List<Complaint> complaints = (List<Complaint>)request.getAttribute("complaints");
for(Complaint complaint : complaints){
%>

<tr>

<td><%= complaint.getComplaint_id()%></td>
<td><%= complaint.getUser_id()%></td>
<td><%= complaint.getZone_type()%></td>
<td><%= complaint.getSub_type()%></td>
<td><%= complaint.getLocation()%></td>
<td><%= complaint.getStatus()%></td>
<td><%= complaint.getCreated_at()%></td>

</tr>

<%
}
%>

</table>

<br>

<a href="adminDashboard.jsp">
Back to Dashboard
</a>

</body>
</html>