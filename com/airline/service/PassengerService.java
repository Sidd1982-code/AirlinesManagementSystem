package com.airline.service;

import java.util.*;
import com.airline.model.*;

public class PassengerService {
    private List<Passenger> passengers = new ArrayList<>();

    public void addPassenger(Scanner sc) {
        System.out.print("Enter Passenger ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        passengers.add(new Passenger(id, name));
        System.out.println("✅ Passenger added successfully!");
    }

    public void viewPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }

    public void bookTicket(Scanner sc, FlightService flightService) {
        System.out.print("Enter Passenger ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter Flight ID: ");
        int fid = sc.nextInt();

        Passenger passenger = null;
        for (Passenger p : passengers) {
            if (p.getPassengerId() == pid) passenger = p;
        }

        if (passenger == null) {
            System.out.println("❌ Passenger not found!");
            return;
        }

        Flight flight = flightService.getFlightById(fid);
        if (flight == null || flight.getAvailableSeats() <= 0) {
            System.out.println("❌ Flight not available!");
            return;
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        passenger.setBookedFlightId(fid);
        System.out.println("✅ Ticket booked successfully!");
    }

    public void cancelTicket(Scanner sc) {
        System.out.print("Enter Passenger ID to cancel booking: ");
        int pid = sc.nextInt();

        for (Passenger p : passengers) {
            if (p.getPassengerId() == pid) {
                if (p.getBookedFlightId() == -1) {
                    System.out.println("❌ No booking found for this passenger.");
                    return;
                }
                p.setBookedFlightId(-1);
                System.out.println("✅ Ticket cancelled successfully!");
                return;
            }
        }
        System.out.println("❌ Passenger not found!");
    }
}
