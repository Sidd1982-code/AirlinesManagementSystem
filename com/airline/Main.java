package com.airline;

import java.util.*;
import com.airline.model.*;
import com.airline.service.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlightService flightService = new FlightService();
        PassengerService passengerService = new PassengerService();

        while (true) {
            System.out.println("\n===== Airline Management System =====");
            System.out.println("1. Add Flight");
            System.out.println("2. View All Flights");
            System.out.println("3. Update Flight");
            System.out.println("4. Delete Flight");
            System.out.println("5. Add Passenger");
            System.out.println("6. View All Passengers");
            System.out.println("7. Book Ticket");
            System.out.println("8. Cancel Ticket");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    flightService.addFlight(sc);
                    break;
                case 2:
                    flightService.viewFlights();
                    break;
                case 3:
                    flightService.updateFlight(sc);
                    break;
                case 4:
                    flightService.deleteFlight(sc);
                    break;
                case 5:
                    passengerService.addPassenger(sc);
                    break;
                case 6:
                    passengerService.viewPassengers();
                    break;
                case 7:
                    passengerService.bookTicket(sc, flightService);
                    break;
                case 8:
                    passengerService.cancelTicket(sc);
                    break;
                case 9:
                    System.out.println("Thank you for using Airline Management System!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
