package com.met.airlines.dao;

import com.met.airlines.model.Flight;
import com.met.airlines.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    public List<Flight> searchFlights(String from, String to, String date) {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flight WHERE LOWER(`from`) = LOWER(?) AND LOWER(`to`) = LOWER(?) AND date = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, from);
            ps.setString(2, to);
            ps.setDate(3, Date.valueOf(date));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Flight f = new Flight();
                    f.setId(rs.getInt("id"));
                    f.setFlightNumber(rs.getString("flight_number"));
                    f.setFrom(rs.getString("from"));
                    f.setTo(rs.getString("to"));
                    f.setDate(rs.getDate("date"));
                    f.setFlightTime(rs.getTime("flight_time"));
                    f.setPrice(rs.getDouble("price"));
                    flights.add(f);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }
}
