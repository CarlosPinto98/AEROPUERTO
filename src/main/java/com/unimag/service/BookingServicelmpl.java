package com.unimag.service;

import com.unimag.DTO.BookingDTO;
import com.unimag.DTO.BookingDTO.*;
import com.unimag.entidades.Booking;
import com.unimag.entidades.Passenger;
import com.unimag.mappers.BookingMapper;
import com.unimag.repository.BookingRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
@Transactional

public class BookingServicelmpl implements BookingService{

    private final PassengerServiceImpl passengerService;
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;

    @Override
    public BookingDTO create(BookingCreateRequest createRequest) {
        Passenger p = passengerService.get(createRequest.passengerId());

        Booking b = bookingMapper.toEntity(createRequest);
        b.setPassenger(p); // Asignamos la relación Passenger
        b.setCreatedAt(OffsetDateTime.now());
        p.addBooking(b);

        b = bookingRepository.save(b);

        return bookingMapper.toDTO(b);
    }

    @Override
    public BookingDTO get(Long id) {
        return bookingMapper.toDTO(getObject(id));
    }

    @Override
    public void delete(Long id) {
        bookingRepository.deleteById(id);
    }

    public Booking getObject(Long id){
        return bookingRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Booking not found"));
    }
}
