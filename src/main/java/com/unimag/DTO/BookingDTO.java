package com.unimag.DTO;

<<<<<<< HEAD
=======
import com.unimag.entidades.Passenger;

>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
import java.io.Serializable;
import java.time.OffsetDateTime;

public class BookingDTO {

    public record bookingCreateRequest(Long passengerId) implements Serializable{}
<<<<<<< HEAD
    public record bookingUpdateRequest(Long passengerId )implements Serializable{}
    public record bookingResponse(long id, OffsetDateTime createdAt,  PassengerDTO.passengerResponse passenger) implements Serializable {}
=======
    public record passengerDTO(Long passengerId )implements Serializable{}
    public record bookingResponse(long id, OffsetDateTime createdAt, Passenger passenger) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
}
