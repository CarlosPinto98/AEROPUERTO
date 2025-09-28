package com.unimag.mappers;

import com.unimag.DTO.BookingDTO;
import com.unimag.entidades.Booking;
import com.unimag.entidades.Passenger;
import com.unimag.repository.BookingRepository;
import com.unimag.repository.PassengerRepository;
import jakarta.persistence.EntityNotFoundException;

public class BookingMapper {

    PassengerRepository passengerRepository;
    Passenger passenger;
    BookingRepository bookingRepository;
    PassengerMapper passengerMapper;
    public Booking toEntity(BookingDTO.bookingCreateRequest request) {
        Passenger foundPassenger = passengerRepository.findById(request.passengerId()).orElseThrow(() -> new EntityNotFoundException("Passenger not found"));
        Booking booking = Booking.builder().passenger(foundPassenger).build();
        return booking;
    }

    public BookingDTO.bookingResponse toDTO(long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Booking not found"));

        return new BookingDTO.bookingResponse(
                booking.getId(),
                booking.getCreatedAt(),
                passengerMapper.toDTO(id));
    }
}
