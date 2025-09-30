package com.unimag.DTO;

import com.unimag.entidades.Cabin;

import java.io.Serializable;

public class SeatInventoryDTO {

    public record seatInventoryCreateRequest(Integer totalSeats, Integer availableSeats, Cabin cabin, Long flightId) implements Serializable {}
    public record seatInventoryUpdateRequest( Integer totalSeats, Integer availableSeats, String cabin) implements Serializable {}

    public record seatInventoryDtoResponse(Long id,Integer totalSeats, Integer availableSeats, String cabin, Long flight_id) implements Serializable{}


}
