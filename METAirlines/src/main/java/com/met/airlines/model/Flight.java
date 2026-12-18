package com.met.airlines.model;

import java.sql.Date;
import java.sql.Time;

public class Flight {
    private int id;
    private String flightNumber;
    private String from;
    private String to;
    private Date date;
    private Time flightTime;
    private double price;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public Time getFlightTime() { return flightTime; }
    public void setFlightTime(Time flightTime) { this.flightTime = flightTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
