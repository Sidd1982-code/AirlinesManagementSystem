package com.airline.service;

import java.util.*;
import com.airline.model.Flight;

public class FlightService {
    private List<Flight> flights = new ArrayList<>();

    public void addFlight(Scanner sc) {
        System.out.print("Enter Flight ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Source: ");
        String src = sc.nextLine();
        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();
        System.out.print("Enter Available Seats: ");
        int seats = sc.nextInt();

        flights.add(new Flight(id, src, dest, seats));
        System.out.println("✅ Flight added successfully!");
    }

    public void viewFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    public Flight getFlightById(int id) {
        for (Flight f : flights) {
            if (f.getFlightId() == id) return f;
        }
        return null;
    }

    public void updateFlight(Scanner sc) {
        System.out.print("Enter Flight ID to update: ");
        int id = sc.nextInt();
        Flight flight = getFlightById(id);
        if (flight == null) {
            System.out.println("❌ Flight not found!");
            return;
        }
        System.out.print("Enter new available seats: ");
        int newSeats = sc.nextInt();
        flight.setAvailableSeats(newSeats);
        System.out.println("✅ Flight updated successfully!");
    }

    public void deleteFlight(Scanner sc) {
        System.out.print("Enter Flight ID to delete: ");
        int id = sc.nextInt();
        Flight flight = getFlightById(id);
        if (flight != null) {
            flights.remove(flight);
            System.out.println("✅ Flight deleted successfully!");
        } else {
            System.out.println("❌ Flight not found!");
        }
    }
}
