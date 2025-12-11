package main;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service responsible for managing flights and reservations.
 * Uses in-memory lists for storage.
 */
public class FlightService {

    private final List<Flight> flights = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    /**
     * Search flights by destination and date (ignores time, matches on LocalDate).
     */
    public List<Flight> searchFlights(String destination, LocalDateTime date) {
        if (destination == null || date == null) {
            return new ArrayList<>();
        }

        LocalDate searchDate = date.toLocalDate();

        List<Flight> result = new ArrayList<>();

        for (Flight f : flights) {
            boolean matchesDestination = f.getDestination().equalsIgnoreCase(destination);
            boolean matchesDate = f.getDepartureTime().toLocalDate().equals(searchDate);
            boolean hasSeats = f.getAvailableSeats() > 0;

            if (matchesDestination && matchesDate && hasSeats) {
                result.add(f);
            }
        }

        return result;
    }

    /**
     * Book a flight for a customer.
     * Throws IllegalArgumentException if seats are invalid or insufficient.
     */
    public Reservation bookFlight(String customerName, Flight flight, int seats) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null");
        }
        if (!flights.contains(flight)) {
            throw new IllegalArgumentException("Flight is not managed by this service");
        }
        flight.reduceAvailableSeats(seats);
        Reservation reservation = new Reservation(customerName, flight, seats);
        reservations.add(reservation);
        return reservation;
    }

    /**
     * Get all reservations for a specific customer.
     */
    public List<Reservation> getReservationsForCustomer(String customerName) {
        if (customerName == null) return Collections.emptyList();
        List<Reservation> result = new ArrayList<>();

        for (Reservation r : reservations) {
            if (r.getCustomerName().equalsIgnoreCase(customerName)) {
                result.add(r);
            }
        }
        return result;
    }
}
