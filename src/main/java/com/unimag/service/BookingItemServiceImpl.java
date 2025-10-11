package com.unimag.service;

import com.unimag.DTO.BookingItemDTO;
import com.unimag.DTO.FlightDTO;
import com.unimag.entidades.Booking;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Flight;
import com.unimag.mappers.BookingItemMapper;
import com.unimag.repository.BookingItemRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor

public class BookingItemServiceImpl implements BookingItemService {

    private final BookingItemRepository bookingItemRepository;
    private final BookingItemMapper bookingItemMapper;
    private final BookingServicelmpl bookingServicelmpl;
    private final FlightServiceImpl flightServiceImpl;


    @Override
    public BookingItemDTO create(BookingItemDTO.bookingItemCreateRequest bookingItemCreateRequest) {

        BookingItem bookingItem = bookingItemMapper.toEntity(bookingItemCreateRequest);

        // Obtener entidades asociadas
        Flight flight = flightServiceImpl.getFlight(bookingItemCreateRequest.flightId());
        Booking booking = bookingServicelmpl.get(bookingItemCreateRequest.bookingId());

        // Asignar relaciones
        bookingItem.setBooking(booking);
        bookingItem.setFlight(flight);

        // Asociar el item al booking
        if (booking.getItems() == null) {
            booking.setItems(new ArrayList<>());
        }
        booking.getItems().add(bookingItem);

        // Asociar el item al vuelo
        if (flight.getBookingItems() == null) {
            flight.setBookingItems(new ArrayList<>());
        }
        flight.getBookingItems().add(bookingItem);

        // Guardar el item
        bookingItem = bookingItemRepository.save(bookingItem);

        return bookingItemMapper.toDTO(bookingItem);

    }

    @Override
    public BookingItemDTO update(BookingItem bookingItem, BookingItemDTO.bookingItemUpdateRequest request) {
        bookingItemMapper.updateEntity(request, bookingItem);
        if (bookingItem.getFlight() != null && !Objects.equals(bookingItem.getFlight().getId(), request.flightId())) {
            FlightDTO.flightResponse flight = flightServiceImpl.getFlight(request.flightId()); // Asumiendo que existe este método
            bookingItem.getFlight().getBookingItems().remove(bookingItem);
            bookingItem.setFlight(flight);
        }

        if (bookingItem.getBooking() != null && !Objects.equals(bookingItem.getBooking().getId(), request.bookingId())) {
            Booking booking = bookingServicelmpl.getEntity(request.bookingId()); // Asumiendo que existe este método
            bookingItem.getBooking().getItems().remove(bookingItem);
            bookingItem.setBooking(booking);
        }

        BookingItem savedItem = bookingItemRepository.save(bookingItem);
        return bookingItemMapper.toDTO(savedItem);

    }

    @Override
    public void delete(Long id) {
        bookingItemRepository.deleteById(id);
    }

    @Override
    public BookingItem findBookingItem(Long id) {
        return bookingItemRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Booking Item not found"));
    }

    @Override
    public List<BookingItemDTO> findAll() {
        return bookingItemRepository.findAll().stream().map(bookingItemMapper::toDTO).toList();
    }
}
