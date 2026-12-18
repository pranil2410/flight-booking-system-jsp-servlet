package com.met.airlines.model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

public class Booking {
    private int id;
    private int userId;
    private int flightId;
    private Timestamp bookingDate;

    // Joined fields from Flight table for display
    private String flightNumber;
    private String from;
    private String to;
    private Date flightDate;
    private Time flightTime;
    private double price;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getFlightId() { return flightId; }
    public void setFlightId(int flightId) { this.flightId = flightId; }
    public Timestamp getBookingDate() { return bookingDate; }
    public void setBookingDate(Timestamp bookingDate) { this.bookingDate = bookingDate; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }
    public Date getFlightDate() { return flightDate; }
    public void setFlightDate(Date flightDate) { this.flightDate = flightDate; }
    public Time getFlightTime() { return flightTime; }
    public void setFlightTime(Time flightTime) { this.flightTime = flightTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
