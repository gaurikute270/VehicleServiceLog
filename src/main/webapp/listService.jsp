<%@ page import="java.util.*,com.vehicle.model.VehicleService" %>
<html>
<head>
<title>Service List</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Vehicle Service History</h2>
<a href="addService.jsp"> Add New Service</a><br><br>

<table border="1" cellpadding="8" cellspacing="0">
<tr>
    <th>ID</th>
    <th>Date</th>
    <th>Mileage</th>
    <th>Cost</th>
    <th>Notes</th>
    <th>Action</th>
</tr>

<%
List<VehicleService> list = (List<VehicleService>) request.getAttribute("listService");
if (list != null && !list.isEmpty()) {
    for (VehicleService s : list) {
%>
<tr>
    <td><%=s.getId()%></td>
    <td><%=s.getDate()%></td>
    <td><%=s.getMileage()%></td>
    <td><%=s.getCost()%></td>
    <td><%=s.getNotes()%></td>
    <td>
        <a href="editService?id=<%=s.getId()%>"> Edit</a> |
        <a href="deleteService?id=<%=s.getId()%>" onclick="return confirm('Are you sure you want to delete this record?');"> Delete</a>
    </td>
</tr>
<%
    }
} else {
%>
<tr><td colspan="6">No records found.</td></tr>
<%
}
%>
</table>
</body>
</html>
