package com.met.airlines.servlet;

import com.met.airlines.dao.FlightDAO;
import com.met.airlines.model.Flight;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/searchFlights")
public class SearchFlightServlet extends HttpServlet {
    private final FlightDAO flightDAO = new FlightDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String from = req.getParameter("from");
        String to = req.getParameter("to");
        String date = req.getParameter("date");

        List<Flight> flights = flightDAO.searchFlights(from, to, date);

        if (flights != null && !flights.isEmpty()) {
            req.setAttribute("flights", flights);
            RequestDispatcher rd = req.getRequestDispatcher("search-results.jsp");
            rd.forward(req, res);
        } else {
            res.setContentType("text/html");
            req.setAttribute("message", "No flights found for the selected route and date.");
            RequestDispatcher rd = req.getRequestDispatcher("search.jsp");
            rd.include(req, res);
        }
    }
}
