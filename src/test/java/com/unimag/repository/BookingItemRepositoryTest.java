package com.unimag.repository;

import com.unimag.entidades.Booking;
import com.unimag.entidades.Cabin;
import com.unimag.entidades.Flight;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;


class BookingItemRepositoryTest extends AirportRepositoryTest {

    @Autowired
    private BookItemRepository bookItemRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private AirportRepository airportRepository;


    @Test
    void findBookingItemsByBookingId() {
        // Creamos los objeto de prueba
        var booking = Booking.builder().build();
        Booking savedBooking = bookingRepository.save(booking);

        var bookingItems1 = BookingItemRepository.builder().booking(savedBooking).segmentOrder(4).build();
        var bookingItems2 = BookingItemRepository.builder().booking(savedBooking).segmentOrder(2).build();

        // Se guardan los bookingItems
        bookItemRepository.saveAll(List.of(bookingItems1, bookingItems2));


        List<BookingItemRepository> byBookingId = repository.findByBookingId(savedBooking.getId());

        // Se comprueba que el objeto no este vacio y que tenga la longitud de los bookings realizados
        assertThat(byBookingId).isNotNull().hasSize(2);

        // Se comprueba el ordenamiento
        assertThat(byBookingId.get(0).getSegmentOrder()).isEqualTo(2);
        assertThat(byBookingId.get(1).getSegmentOrder()).isEqualTo(4);
    }


    @Test
    @DisplayName("BookingItemRepository: Contar los asientos
    void calculateTotalByBookingId() {

        // Datos de prueba
        var booking = Booking.builder().build(); // No necesitas id(1L), JPA lo genera
        Booking savedBooking = bookingRepository.save(booking);

        var bookingItems1 = BookingItemRepository.builder()
                .booking(savedBooking)
                .price(new BigDecimal("100"))
                .build();
        var bookingItems2 = BookingItemRepository.builder()
                .booking(savedBooking)
                .price(new BigDecimal("200"))
                .build();

        BookingItemRepository.saveAll(List.of(bookingItems1, bookingItems2));

        // LLamo al metodo del repositorio
        BigDecimal totalCalculado = BookingItemRepository.calculateTotalByBookingId(savedBooking.getId());

        // Verificamos la suma
        assertThat(totalCalculado).isEqualTo(new BigDecimal("300.00"));

    }

    @Test
    void countBookedSeats() {
        var flight = Flight.builder().build();
        Flight savedFlight = flightRepository.save(flight);

        var bookingItem1 =  BookingItemRepository.builder().flight(savedFlight).
                cabin(Cabin.BUSINESS).build();
        var bookingItem2 =  BookingItemRepository.builder().flight(savedFlight).
                cabin(Cabin.BUSINESS).build();

        repository.saveAll(List.of(bookingItem1, bookingItem2));

        Long asientosReservados = bookItemRepository.countBookedSeats(savedFlight.getId(),
                Cabin.BUSINESS
        );

        assertThat(asientosReservados).isNotNull();
        assertThat(asientosReservados).isEqualTo(2L);
    }
}