package com.airline.model;

public class Passenger {
    private int passengerId;
    private String name;
    private int bookedFlightId;

    public Passenger(int passengerId, String name) {
        this.passengerId = passengerId;
        this.name = name;
        this.bookedFlightId = -1; // no booking initially
    }

    public int getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public int getBookedFlightId() { return bookedFlightId; }
    public void setBookedFlightId(int flightId) { this.bookedFlightId = flightId; }

    @Override
    public String toString() {
        String bookingInfo = (bookedFlightId == -1) ? "No Booking" : "Flight ID: " + bookedFlightId;
        return "Passenger [ID=" + passengerId + ", Name=" + name + ", Booking=" + bookingInfo + "]";
    }
}
