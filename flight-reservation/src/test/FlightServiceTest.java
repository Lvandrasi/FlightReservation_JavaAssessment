package test;

import main.Flight;
import main.FlightService;
import main.Reservation;
import org.junit.jupiter.api.*;
//import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {

    private FlightService flightService;
    private Flight nyMorning;
    private Flight nyEvening;

    @BeforeEach
    void setUp() {
        flightService = new FlightService();

        nyMorning = new Flight("SQ101", "New York",
                LocalDateTime.of(2025, 1, 10, 9, 0),
                10);

        nyEvening = new Flight("SQ102", "New York",
                LocalDateTime.of(2025, 1, 10, 18, 30),
                5);

        Flight london = new Flight("SQ201", "London",
                LocalDateTime.of(2025, 1, 11, 12, 15),
                8);

        flightService.addFlight(nyMorning);
        flightService.addFlight(nyEvening);
        flightService.addFlight(london);
    }

    @Test
    void searchFlights_returnsMatchingFlights() {
        List<Flight> result = flightService.searchFlights("New York",
                LocalDateTime.of(2025, 1, 10, 0, 0));

        assertEquals(2, result.size());
        assertTrue(result.contains(nyMorning));
        assertTrue(result.contains(nyEvening));
    }

    @Test
    void searchFlights_returnsEmptyWhenNoFlights() {
        List<Flight> result = flightService.searchFlights("Tokyo",
                LocalDateTime.of(2025, 1, 10, 0, 0));

        assertTrue(result.isEmpty());
    }

    @Test
    void bookFlight_reducesAvailableSeatsAndCreatesReservation() {
        int seatsToBook = 3;
        int beforeSeats = nyMorning.getAvailableSeats();

        Reservation reservation = flightService.bookFlight("Alice", nyMorning, seatsToBook);

        assertNotNull(reservation);
        assertEquals("Alice", reservation.getCustomerName());
        assertEquals(seatsToBook, reservation.getSeatsBooked());
        assertEquals(beforeSeats - seatsToBook, nyMorning.getAvailableSeats());
    }

    @Test
    void bookFlight_throwsWhenNotEnoughSeats() {
        int seatsToBook = 20; // more than available

        assertThrows(IllegalArgumentException.class, () ->
                flightService.bookFlight("Bob", nyMorning, seatsToBook));
    }

    @Test
    void getReservationsForCustomer_returnsOnlyTheirReservations() {
        flightService.bookFlight("Alice", nyMorning, 2);
        flightService.bookFlight("Alice", nyEvening, 1);
        flightService.bookFlight("Bob", nyEvening, 1);

        List<Reservation> aliceReservations = flightService.getReservationsForCustomer("Alice");

        assertEquals(2, aliceReservations.size());
        assertTrue(aliceReservations.stream()
                .allMatch(r -> r.getCustomerName().equalsIgnoreCase("Alice")));
    }
}
