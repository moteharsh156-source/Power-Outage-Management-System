<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.project.model.Complaints" %>
    
<% List <Complaints> list = (List<Complaints>) request.getAttribute("complaints");%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Complaints</title>
</head>
<body>


<form action = "SearchServlet" method = "post">


<h1>Search Complaints</h1>

<strong>Search complaints reported by citizens</strong>

<strong>Search by :</strong>
<br><br>
<strong>Complaint Id :</strong>
<input type = "number" name = "complaint_id">
<br><br>

 <strong>Location:</strong>
    <input type="text" name="location">
    <br><br>
    <input type="submit" value="Search">

    <br><br>
    
</form>
<hr>

<% //1st condition is for wheater the table is there or not and other one is for wheater the value is there or not 
if(list != null && !list.isEmpty()){
%>
<strong>Complaints</strong>

<table>

<tr>
<th>Complaint Id</th>
<th>User Id</th>
<th>Zone</th>
<th>Problem</th>
<th>Location</th>
<th>Status</th>
<th>Time</th>
<th>Action</th>
</tr>

<% 
for(Complaints cmp : list){
%>

<tr>

<td><%=cmp.getComplaint_id() %></td>
<td> <%= cmp.getUser_id()%></td>
<td><%= cmp.getZone_type()%></td>
<td><%=cmp.getSub_type() %></td>
<td><%=cmp.getExact_address() %>></td>
<td><%=cmp.getStatus() %></td>
<td><%= cmp.getCreated_at()%></td>
<td><a href = "ViewServlet?complaint_id=<%=cmp.getComplaint_id()%>">view
</a></td>

</tr>
<%
        }
%>

    </table>

<%
    } else {
%>

    <h3>No Complaint Found</h3>

<%
    }
%>

</body>
</html>