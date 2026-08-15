<%---- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "com.project.model.*" %>

<%
User us = (User) session.getAttribute("us");

if(us == null){
	response.sendRedirect("login.jsp");
	return;
}

String pagename = request.getParameter("page");
if(pagename == null){
	pagename = "home";
}

/*Complaints cmp = (Complaints) session.getAttribute("cmp");

if(cmp == null){
	
	response.sendRedirect("login.jsp");
	return;
}
*/
%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Technician Dashboard</title>
</head>

<body>
<div class = "dashboard">
<div class = "sidebar">

<h1>Technician Dashboard</h1>


<a href = "techniciandashboard.jsp" ><button>Home</button></a>
<br><br>

<a href = "techniciandashboard.jsp?page=complaints"><button>
Complaints
</button>
</a>
<br><br>


<a href = "techiciandashboard.jsp?page = search"><button>Search</button></a>
<br><br>

<a href = "techiciandashboard.jsp?page = profile"><button>My Profile</button></a>
<br><br>

<a href = "techiciandashboard.jsp?page = update"><button>Update profile</button></a>
<br><br>

<a href = "LogoutServlet"><button>Logout</button></a>

</div>
</div>

<div class = "content">

<% 

if(pagename.equals("home")){
	
	%>
	 <h1>Power-Outage-Management-System</h1>
	 <hr>
	 
	 <h2>Welcome <%=us.getFull_name() %></h2>
	
	 <p>Technician Dashboard</p>
	 
<%}
else if(pagename.equals("complaints")){
	%>
	<jsp:include page = "complaints.jsp"/>
	 
<%}
else if(pagename.equals("search")){
	%>
    <jsp:include page = "searchcomplaints.jsp"/>
<%}
else if(pagename.equals("profile")){%>

<jsp:include page = "profile.jsp"/>

<%} 
else if (pagename.equals("update")){
%>	

<jsp:include page = "technicianupdate.jsp"/>
<%
}
%>


</div>


</body>
</html>
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.project.model.User"%>

<%
User us = (User) session.getAttribute("us");

if(us == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Technician Dashboard</title>

</head>

<body>

<h1>Technician Dashboard</h1>

<hr>

<h2>Welcome <%= us.getFull_name() %></h2>

<p>Power Outage Management System</p>

<br>


<a href="techniciandashboard.jsp">
    <button>Home</button>
</a>

<br><br>


<a href="techniciandashboard.jsp?page=complaints">
    <button>Complaints</button>
</a>

<br><br>

<a href="techniciandashboard.jsp?page=search">
    <button>Search Complaints</button>
</a>

<br><br>

<a href="AssignWorkServlet">
    <button>Assigned Work</button>
</a>

<br><br>

<a href="techniciandashboard.jsp?page=profile">
    <button>My Profile</button>
</a>

<br><br>


<a href="techniciandashboard.jsp?page=update">
    <button>Update Profile</button>
</a>

<br><br>

<a href="LogoutServlet">
    <button>Logout</button>
</a>

<hr>

<%

String pagename = request.getParameter("page");

if(pagename == null){
    
    
%>

    <h2>Technician Home</h2>

    <p>Welcome to the Technician Dashboard.</p>

    <p>
        From here you can search and manage complaints
        reported by citizens.
    </p>

<%
}
else if(pagename.equals("complaints")){

%>

    <jsp:include page="complaints.jsp"/>

<%
}
else if(pagename.equals("search")){

%>

    <jsp:include page="searchcomplaints.jsp"/>

<%
}


else if(pagename.equals("assigned")){

%>

    <jsp:include page="assignwork.jsp"/>

<%
}


else if(pagename.equals("profile")){

%>

    <jsp:include page="profile.jsp"/>

<%
}
else if(pagename.equals("update")){

%>

    <jsp:include page="updateprofile.jsp"/>

<%
}

%>

</body>
</html>


