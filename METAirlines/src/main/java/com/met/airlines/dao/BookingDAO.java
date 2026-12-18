package com.met.airlines.dao;

import com.met.airlines.model.Booking;
import com.met.airlines.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public boolean bookFlight(int userId, int flightId) {
        String sql = "INSERT INTO booking (user_id, flight_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, flightId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Booking> getBookingsByUserId(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.id, b.user_id, b.flight_id, b.booking_date, " +
                     "f.flight_number, f.`from`, f.`to`, f.date AS flight_date, f.flight_time, f.price " +
                     "FROM booking b " +
                     "JOIN flight f ON b.flight_id = f.id " +
                     "WHERE b.user_id = ? " +
                     "ORDER BY f.date DESC, f.flight_time DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Booking b = new Booking();
                    b.setId(rs.getInt("id"));
                    b.setUserId(rs.getInt("user_id"));
                    b.setFlightId(rs.getInt("flight_id"));
                    b.setBookingDate(rs.getTimestamp("booking_date"));
                    b.setFlightNumber(rs.getString("flight_number"));
                    b.setFrom(rs.getString("from"));
                    b.setTo(rs.getString("to"));
                    b.setFlightDate(rs.getDate("flight_date"));
                    b.setFlightTime(rs.getTime("flight_time"));
                    b.setPrice(rs.getDouble("price"));
                    bookings.add(b);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public boolean cancelBooking(int bookingId, int userId) {
        String sql = "DELETE FROM booking WHERE id = ? AND user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
