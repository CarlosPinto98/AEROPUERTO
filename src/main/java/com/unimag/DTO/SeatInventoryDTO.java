package com.unimag.DTO;

import com.unimag.entidades.Cabin;
import com.unimag.entidades.Flight;

import java.io.Serializable;

public class SeatInventoryDTO {

    public record seatInventoryCreateRequest(Integer totalSeats, Integer availableSeats, Cabin cabin) implements Serializable {}
    public record seatInventoryUpdateRequest( Integer totalSeats, Integer availableSeats, String cabin) implements Serializable {}
    public record seatInventoryRequest(Cabin cabin, Integer availableSeats, Flight flightId) implements Serializable {}
    public record seatInventoryResponse(Long id, Integer totalSeats, Integer availableSeats, Cabin cabin, String flight_id) implements Serializable{}

    public record seatInventoryFlightView(
            Long seatInventoryId, Integer totalSeats, Integer availableSeats, Cabin cabin) implements Serializable {}
}
