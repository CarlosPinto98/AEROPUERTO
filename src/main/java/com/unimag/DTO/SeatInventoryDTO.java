package com.unimag.DTO;

import com.unimag.entidades.Cabin;

import java.io.Serializable;

public class SeatInventoryDTO {

    public record seatInventoryCreateRequest(Integer totalSeats, Integer availableSeats, Cabin cabin, Long flightId) implements Serializable {}
    public record seatInventoryUpdateRequest(Long seatInventoryId,  Integer totalSeats, Integer availableSeats, Cabin cabin,Long flightID) implements Serializable {}
    public record seatInventoryDtoResponse(Long seatInventoryId,Integer totalSeats, Integer availableSeats, Cabin cabin, Long flightID) implements Serializable{}
}
