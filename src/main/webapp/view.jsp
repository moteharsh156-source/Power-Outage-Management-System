<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import ="com.project.model.Complaints"%>

<% 
Complaints cmp = (Complaints) request.getAttribute("complaint");

if (cmp == null){
	
	response.sendRedirect("techniciandashboard.jsp?page=home");
	return;
}

%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View</title>
</head>
<body>

<h1>Complaint Details</h1>
<hr>

<h3>Complaint ID :</h3>
<%= cmp.getComplaint_id() %>
<h3>User ID :</h3>
<%= cmp.getUser_id() %>
<h3>Zone type :</h3>
<%= cmp.getZone_type()%>
<h3>Complaint type :</h3>
<%= cmp.getSub_type()%>
<h3>Location :</h3>
<%= cmp.getLocation() %>
<h3>Exact Address :</h3>
<%= cmp.getExact_address() %>
<h3>Description :</h3>
<%= cmp.getDescription()%>
<h3>Status :</h3>
<%= cmp.getStatus() %>
<h3>Time : </h3>
<%= cmp.getCreated_at() %>
<br>

<a href = "techniciandashboard.jsp?page=search"><button>Back</button></a>
</body>
</html>