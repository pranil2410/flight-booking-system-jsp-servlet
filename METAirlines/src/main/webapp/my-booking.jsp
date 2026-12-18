<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.met.airlines.model.Booking" %>
<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
%>
<!DOCTYPE html>
<html>
<head><title>My Bookings - MET Airlines</title></head>
<body style="font-family: Arial, sans-serif; margin: 40px;">
    <a href="search.jsp">Search Flights</a> | <a href="logout">Logout</a>
    <h2>My Bookings</h2>
    <% if (bookings == null || bookings.isEmpty()) { %>
        <p>You have no bookings yet.</p>
    <% } else {
        for (Booking b : bookings) { %>
            <div style="border: 1px solid #333; padding: 15px; margin-bottom: 15px; width: 420px; border-radius: 8px;">
                <p><b>Booking ID:</b> <%= b.getId() %></p>
                <p><b>Flight Number:</b> <%= b.getFlightNumber() %></p>
                <p><b>Route:</b> <%= b.getFrom() %> → <%= b.getTo() %></p>
                <p><b>Flight Date & Time:</b> <%= b.getFlightDate() %> | <%= b.getFlightTime() %></p>
                <p><b>Price:</b> ₹<%= b.getPrice() %></p>
                <form action="cancelBooking" method="post" onsubmit="return confirm('Cancel this booking?');">
                    <input type="hidden" name="bookingId" value="<%= b.getId() %>">
                    <button type="submit" style="color: red;">Cancel Booking</button>
                </form>
            </div>
    <%  }
       } %>
</body>
</html>
