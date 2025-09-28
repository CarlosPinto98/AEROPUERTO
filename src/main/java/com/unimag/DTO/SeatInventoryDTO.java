package com.unimag.DTO;

import com.unimag.entidades.Cabin;

import java.io.Serializable;

public class SeatInventoryDTO {

    public record seatInventoryCreateRequest(Integer totalSeats, Integer availableSeats, Cabin cabin, Long flightId) implements Serializable {}
    public record seatInventoryUpdateRequest(Long seatInventoryId,  Integer totalSeats, Integer availableSeats, Cabin cabin,Long flightID) implements Serializable {}
<<<<<<< HEAD
    public record seatInventoryDtoResponse(Long seatInventoryId,Integer totalSeats, Integer availableSeats, Cabin cabin) implements Serializable{}
=======
    public record seatInventoryDtoResponse(Long seatInventoryId,Integer totalSeats, Integer availableSeats, Cabin cabin, Long flightID) implements Serializable{}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
}
