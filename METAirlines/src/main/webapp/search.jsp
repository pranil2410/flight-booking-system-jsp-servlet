<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head><title>Search Flights - MET Airlines</title></head>
<body style="font-family: Arial, sans-serif; margin: 40px;">
    <div>
        Welcome, <b><%= session.getAttribute("userName") %></b> |
        <a href="myBookings">My Bookings</a> |
        <a href="logout">Logout</a>
    </div>
    <hr>
    <h2>Search Flights</h2>
    <% if (request.getAttribute("message") != null) { %>
        <p style="color: red;"><%= request.getAttribute("message") %></p>
    <% } %>
    <form action="searchFlights" method="post">
        <p>From: <input type="text" name="from" placeholder="e.g. Mumbai" required></p>
        <p>To: <input type="text" name="to" placeholder="e.g. Delhi" required></p>
        <p>Date: <input type="date" name="date" required></p>
        <button type="submit">Search</button>
    </form>
</body>
</html>
