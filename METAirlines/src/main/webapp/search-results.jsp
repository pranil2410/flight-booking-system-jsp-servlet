<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.met.airlines.model.Flight" %>
<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Flight> flights = (List<Flight>) request.getAttribute("flights");
%>
<!DOCTYPE html>
<html>
<head><title>Search Results - MET Airlines</title></head>
<body style="font-family: Arial, sans-serif; margin: 40px;">
    <a href="search.jsp">← Back to Search</a> | <a href="myBookings">My Bookings</a> | <a href="logout">Logout</a>
    <h2>Available Flights</h2>
    <% if (flights != null) {
        for (Flight f : flights) { %>
            <div style="border: 1px solid #333; padding: 15px; margin-bottom: 15px; width: 420px; border-radius: 8px;">
                <p><b>Flight Number:</b> <%= f.getFlightNumber() %></p>
                <p><b>Route:</b> <%= f.getFrom() %> → <%= f.getTo() %></p>
                <p><b>Date & Time:</b> <%= f.getDate() %> at <%= f.getFlightTime() %></p>
                <p><b>Price:</b> ₹<%= f.getPrice() %></p>
                <form action="bookFlight" method="post">
                    <input type="hidden" name="flightId" value="<%= f.getId() %>">
                    <button type="submit">Book</button>
                </form>
            </div>
    <%  }
       } %>
</body>
</html>
