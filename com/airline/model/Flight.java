package com.airline.model;

public class Flight {
    private int flightId;
    private String source;
    private String destination;
    private int availableSeats;

    public Flight(int flightId, String source, String destination, int availableSeats) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.availableSeats = availableSeats;
    }

    public int getFlightId() { return flightId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int seats) { this.availableSeats = seats; }

    @Override
    public String toString() {
        return "Flight [ID=" + flightId + ", From=" + source + ", To=" + destination + ", Seats=" + availableSeats + "]";
    }
}
