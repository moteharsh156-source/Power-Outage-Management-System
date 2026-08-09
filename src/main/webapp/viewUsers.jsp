<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import = "java.util.List"  %>
<%@ page import = "com.project.model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Users</title>
</head>
<body>

<h1> All Users</h1>
<hr>

<table border = "1" cellpadding ="10">
<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Role</th>
</tr>

<%
List<User> users = (List<User>)request.getAttribute("users");
for(User user : users){
%>

<tr>

<td><%= user.getUser_id() %></td>

<td><%= user.getFull_name() %></td>

<td><%= user.getEmail() %></td>

<td><%= user.getPhone() %></td>

<td><%= user.getRole() %></td>
</tr>

<% } %>

</table>

<br>
<a href="adminDashboard.jsp">Back to Dashboard</a>
<hr>

</body>
</html>