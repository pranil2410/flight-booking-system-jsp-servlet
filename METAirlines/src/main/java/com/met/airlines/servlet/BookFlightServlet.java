package com.met.airlines.servlet;

import com.met.airlines.dao.BookingDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/bookFlight")
public class BookFlightServlet extends HttpServlet {
    private final BookingDAO bookingDAO = new BookingDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        int flightId = Integer.parseInt(req.getParameter("flightId"));

        bookingDAO.bookFlight(userId, flightId);
        res.sendRedirect("myBookings");
    }
}
