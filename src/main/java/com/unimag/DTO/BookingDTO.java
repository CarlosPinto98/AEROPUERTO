package com.unimag.DTO;



import java.io.Serializable;
import java.time.OffsetDateTime;

public class BookingDTO {

    public record bookingCreateRequest(Long passengerId) implements Serializable{}

    public record bookingUpdateRequest(Long passengerId )implements Serializable{}
    public record bookingResponse(long id, OffsetDateTime createdAt,  PassengerDTO.passengerResponse passenger) implements Serializable {}

    public record passengerDTO(Long passengerId )implements Serializable{}

}
