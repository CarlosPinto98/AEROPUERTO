package com.unimag.DTO;

import com.unimag.entidades.Passenger;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class BookingDTO {

    public record bookingCreateRequest(Long passengerId) implements Serializable{}
    public record passengerDTO(Long passengerId )implements Serializable{}
    public record bookingResponse(long id, OffsetDateTime createdAt, Passenger passenger) implements Serializable {}
}
