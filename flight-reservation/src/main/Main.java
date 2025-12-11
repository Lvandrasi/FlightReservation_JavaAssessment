package main;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        FlightService flightService = new FlightService();
        sampleFlights(flightService);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Flight Reservation System");

        boolean isTrue = true;
        while (isTrue) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleSearchFlights(scanner, flightService);
                    break;
                case "2":
                    handleBookFlight(scanner, flightService);
                    break;
                case "3":
                    handleViewReservations(scanner, flightService);
                    break;
                case "0":
                    isTrue = false;
                    System.out.println("Exiting!!!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Search for flights");
        System.out.println("2. Book a flight");
        System.out.println("3. View my reservations");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleSearchFlights(Scanner scanner, FlightService flightService) {
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter date (yyyy-MM-dd): ");
        String dateStr = scanner.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(dateStr, DATE_FORMAT);
            LocalDateTime dateTime = date.atStartOfDay();

            List<Flight> flights = flightService.searchFlights(destination, dateTime);

            if (flights.isEmpty()) {
                System.out.println("No flights found for destination '" + destination + "' on " + dateStr);
            } else {
                System.out.println("Available flights:");
                for (int i = 0; i < flights.size(); i++) {
                    System.out.println((i + 1) + ". " + flights.get(i));
                }
            }
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }
    }

    private static void handleBookFlight(Scanner scanner, FlightService flightService) {
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter date (yyyy-MM-dd): ");
        String dateStr = scanner.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(dateStr, DATE_FORMAT);
            LocalDateTime dateTime = date.atStartOfDay();

            List<Flight> flights = flightService.searchFlights(destination, dateTime);

            if (flights.isEmpty()) {
                System.out.println("No flights found for destination '" + destination + "' on " + dateStr);
                return;
            }

            System.out.println("Available flights:");
            for (int i = 0; i < flights.size(); i++) {
                System.out.println((i + 1) + ". " + flights.get(i));
            }

            System.out.print("Select a flight by number: ");
            String idxStr = scanner.nextLine().trim();
            int index = Integer.parseInt(idxStr) - 1;

            if (index < 0 || index >= flights.size()) {
                System.out.println("Invalid selection.");
                return;
            }

            Flight selectedFlight = flights.get(index);

            System.out.print("Enter your name: ");
            String customerName = scanner.nextLine().trim();

            System.out.print("Enter number of seats to book: ");
            String seatsStr = scanner.nextLine().trim();
            int seats = Integer.parseInt(seatsStr);

            try {
                Reservation reservation = flightService.bookFlight(customerName, selectedFlight, seats);
                System.out.println("Booking successful!");
                System.out.println(reservation);
            } catch (IllegalArgumentException e) {
                System.out.println("Booking failed: " + e.getMessage());
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
    }

    private static void handleViewReservations(Scanner scanner, FlightService flightService) {
        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine().trim();
        List<Reservation> reservations = flightService.getReservationsForCustomer(customerName);

        if (reservations.isEmpty()) {
            System.out.println("No reservations found for '" + customerName + "'.");
        } else {
            System.out.println("Your reservations:");
            reservations.forEach(System.out::println);
        }
    }

    private static void sampleFlights(FlightService flightService) {
        // Some sample data
        flightService.addFlight(new Flight("AA101", "New York",
                LocalDateTime.parse("2025-01-10 09:00", DATE_TIME_FORMAT), 10));
        flightService.addFlight(new Flight("AA102", "Chicago",
                LocalDateTime.parse("2025-01-10 18:30", DATE_TIME_FORMAT), 5));
        flightService.addFlight(new Flight("AA103", "Chicago",
                LocalDateTime.parse("2025-01-10 21:00", DATE_TIME_FORMAT), 7));
        flightService.addFlight(new Flight("AA201", "Dallas",
                LocalDateTime.parse("2025-01-10 12:15", DATE_TIME_FORMAT), 8));
        flightService.addFlight(new Flight("AA301", "San Francisco",
                LocalDateTime.parse("2025-01-10 07:45", DATE_TIME_FORMAT), 2));
    }
}
