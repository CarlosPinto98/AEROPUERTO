package com.unimag.DTO;

import java.io.Serializable;
import java.time.OffsetDateTime;
<<<<<<< HEAD
import java.util.List;
=======
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
import java.util.Set;

public class FlightDTO {

    public record flightCreateRequest(String number, OffsetDateTime arrivalTime,
                                      OffsetDateTime departureTime, Long airlineId, Long originAirportId,
<<<<<<< HEAD
                                      Long destinationAirportId, Set<Long> tagsId) implements Serializable {}
=======
                                      Long destinationAirpotId, Set<Long> tagsId) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05

    {
    }

    public record flightUpdateRequest(Long flightId, String number, OffsetDateTime arrivalTime,
                                      OffsetDateTime departureTime, Long airlineId, Long originAirportId,
<<<<<<< HEAD
                                      Long destinationAirportId, Set<Long> tagsId) implements Serializable {
    }

    public record flightResponse(Long flightId, String number, OffsetDateTime arrivalTime,
                                 OffsetDateTime departureTime, Long airlineId, Long originAirportId,
                                 Long destinationAirportId, Set<TagDTO.tagResponse> tags,
                                 List<SeatInventoryDTO.seatInventoryDtoResponse> seatInventory) implements Serializable {}
=======
                                      Long destinationAirpotId, Set<Long> tagsId) implements Serializable {
    }

    public record flightResponse(Long flightId,  String number, OffsetDateTime arrivalTime,
                                 OffsetDateTime departureTime, Long airlineId, Long originAirportId,
                                 Long destinationAirpotId, Set<Long> tagsId) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05

}
