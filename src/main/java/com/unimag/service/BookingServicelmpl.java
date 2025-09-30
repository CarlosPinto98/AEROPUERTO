package com.unimag.service;

import com.unimag.DTO.BookingDTO.*;
import com.unimag.entidades.Booking;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Passenger;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.BookingMapper;
import com.unimag.repository.BookingRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional

public class BookingServicelmpl implements BookingService{

    private final BookingRepository bookingRepository;


    @Override
    public bookingResponse create(bookingCreateRequest req, Passenger passenger, List<BookingItem> items) {
        Booking bookingSave = bookingRepository.save(BookingMapper.toResponse(req, passenger, items));
        return BookingMapper.toResponse(bookingSave);
    }

    @Override
    public bookingResponse get(Long id) {
        return bookingRepository.findById(id).map(BookingMapper::toResponse).orElseThrow(()-> new NotFoundException("Booking not found".formatted(id)));
    }

    @Override
    public Page<bookingResponse> list(Pageable pageable) {
        return bookingRepository.findAll(pageable).map(BookingMapper::toResponse);
    }

    @Override
    public bookingResponse update(Long id, bookingUpdateRequest req) {
        Booking booking = bookingRepository.findById(id).orElseThrow(()-> new NotFoundException("Booking not found"));
        if (req.update!= null) booking.setCreatedAt(req.updatedAt());
        if (req.passengerId()  != null)booking.setPassenger(req.passengerId());
        if (req.bookItemIds() != null) booking.setItems(req.bookItemIds());

        Booking updatedBooking = bookingRepository.save(booking);
        return BookingMapper.toResponse(updatedBooking);
    }

    @Override
    public void delete(Long id) {
        bookingRepository.deleteById(id);
    }
}
