package com.unimag.mappers;

import com.unimag.DTO.BookingItemDTO;
import com.unimag.entidades.Booking;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Flight;
import com.unimag.repository.BookingItemRepository;
import com.unimag.repository.BookingRepository;
import com.unimag.repository.FlightRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookingItemMapper {

    @Autowired
    private BookingRepository bookingRepository;
    private BookingItemRepository bookingItemsRepository;
    private FlightRepository flightRepository;

    public BookingItem toEntity(BookingItemDTO.bookingItemCreateRequest request) {
        if (request == null) return null;

        Booking booking = bookingRepository.findById(request.bookingId())
                .orElseThrow(() -> new EntityNotFoundException("Booking con id: " + request.bookingId() + " no encontrado"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new EntityNotFoundException("Vuelo con id: " + request.flightId() + " no encontrado"));

        return BookingItem.builder()
                .price(request.price())
                .segmentOrder(request.segmentOrder())
                .cabin(request.cabin())
                .booking(booking)
                .flight(flight)
                .build();
    }




    public BookingItem updateUpdatedEntity(BookingItemDTO.bookingItemUpdateRequest request) {
        if (request == null) return null;

        BookingItem existingItem = BookingItemDTO.bookingItemUpdateRequest.findById(request.bookingItemsId())
                .orElseThrow(() -> new EntityNotFoundException("BookingItem con id: " + request.bookingItemsId() + " no encontrado"));

        Booking booking = bookingRepository.findById(request.bookingId())
                .orElseThrow(() -> new EntityNotFoundException("Booking con id: " + request.bookingId() + " no encontrado"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new EntityNotFoundException("Vuelo con id: " + request.flightId() + " no encontrado"));

        existingItem.setPrice(request.price());
        existingItem.setSegmentOrder(request.segmentOrder());
        existingItem.setCabin(request.cabin());
        existingItem.setBooking(booking);
        existingItem.setFlight(flight);

        return existingItem;
    }


    public BookingItemDTO.bookingItemReponse toResponse(BookingItem bookingItem) {
        if (bookingItem == null) return null;

        return new BookingItemDTO.bookingItemReponse(bookingItem.getFlight().getNumber());
    }



}
