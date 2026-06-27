<%@ page import="java.util.ArrayList" %>
<%@ page import="com.wipro.bus.bean.ScheduleBean" %>

<html>
<head>
    <title>Schedule Details</title>
</head>
<body>

<%
String msg = request.getParameter("msg");

if(msg != null){
%>
    <h3><%= msg %></h3>
<%
}
else{
    ArrayList<ScheduleBean> list =
        (ArrayList<ScheduleBean>)request.getAttribute("scheduleList");

    if(list != null && !list.isEmpty()){
%>

<table border="1">
    <tr>
        <th>Schedule ID</th>
        <th>Source</th>
        <th>Destination</th>
        <th>Start Time</th>
        <th>Arrival Time</th>
    </tr>

<%
        for(ScheduleBean sb : list){
%>
    <tr>
        <td><%= sb.getScheduleId() %></td>
        <td><%= sb.getSource() %></td>
        <td><%= sb.getDestination() %></td>
        <td><%= sb.getStartTime() %></td>
        <td><%= sb.getArrivalTime() %></td>
    </tr>
<%
        }
%>

</table>

<%
    }
    else{
%>
        <h3>No matching schedules exists! Please try again!</h3>
<%
    }
}
%>

</body>
</html>