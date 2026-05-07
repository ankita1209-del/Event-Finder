<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Events</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2 class="title">Events List</h2>

<%
List<String[]> events = (List<String[]>) request.getAttribute("events");

if(events != null && events.size() > 0){
    for(String[] e : events){
%>
        <div class="event">
            <h3><%= e[0] %></h3>
            <p>City: <%= e[1] %></p>
            <p>Category: <%= e[2] %></p>
            <p>Location: <%= e[3] %></p>
            <p>Time: <%= e[4] %></p>
            <p>Ticket: <%= e[5] %></p>
        </div>
<%
    }
} else {
%>
    <p class="no-data">No events found</p>
<%
}
%>

</body>
</html>