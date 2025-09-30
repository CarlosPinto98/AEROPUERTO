package com.unimag.mappers;

import com.unimag.DTO.BookingDTO.*;
import com.unimag.entidades.Booking;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Passenger;
import jakarta.persistence.EntityNotFoundException;



public class BookingMapper {


    public  static Booking toEntity(bookingCreateRequest request) {
        Passenger foundPassenger = passengerRepository.findById(request.passengerId()).orElseThrow(() -> new EntityNotFoundException("Passenger not found"));
        Booking booking = Booking.builder().passenger(foundPassenger).build();
        return booking;
    }

    public static bookingResponse toDTO(long id) {
//        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Booking not found"));
//
//        return new bookingResponse(
//                booking.getId(),
//                booking.getCreatedAt(),
//                PassengerMapper.toDTO(id));
        Booking booking =  bobookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found with ID: " + id));

        PassengerResponse passengerDTO = PassengerMapper.toDTO(booking.getPassenger());

        return new bookingResponse(
                booking.getId(),
                booking.getCreatedAt(),
                passengerDTO
        );

    }


    public static bookingResponse toResponse(BookingItem bookingItem) {
        Long bookingId =bookingItem.getBooking() != null ? bookingItem.getBooking().getId() : null;
        Long flightId = bookingItem.getFlight() != null ? bookingItem.getFlight().getId() : null;

        return new bookingResponse((
                bookingItem.getId(),
                bookingId,
                bookingItem.getPrice(),
                bookingItem.getSegmentOrder(),
                flightId
        );

    }


}
