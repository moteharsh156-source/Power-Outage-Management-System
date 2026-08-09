<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.project.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"Admin".equalsIgnoreCase(user.getRole())) {
    	response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>
<body>

<h1>Power Outage Management System</h1>

<hr>
<h2>Welcome <%= user.getFull_name() %> ,</h2>
<hr>

<h2>Admin Dashboard</h2>

<ul>

    <li>
        <a href="ViewUserServlet">User Management</a>
    </li>
    
    <li>
        <a href="ViewComplaintServlet">Complaint Management</a>
    </li>
    
    <li>
        <a href="ManageTechnicianServlet">Technician Management</a>
    </li>

    <li>
        <a href="AssignTechnicianServlet">Assign Technician</a>
    </li>

    <li>
        <a href="DashboardReportServlet">Dashboard Statistics / Reports</a>
    </li>

    <li>
        <a href="LogoutServlet">Logout</a>
    </li>

</ul>

<hr>

</body>
</html>