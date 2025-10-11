package com.unimag.DTO;
import org.hibernate.mapping.List;

import java.io.Serializable;
import java.time.OffsetDateTime;

import java.util.Set;

public class FlightDTO {

    public record flightCreateRequest(
            String totalSeats,
            String availableSeats, String cabin) implements Serializable {
    }



    public record flightUpdateRequest(Long flightId, String number, OffsetDateTime arrivalTime,
                                      OffsetDateTime departureTime, Long airlineId, Long originAirportId,
                                      Long destinationAirportId, Set<Long> tagsId) implements Serializable {
    }

    public record flightResponse(Long flightId, String number, OffsetDateTime arrivalTime,
                                 OffsetDateTime departureTime, Long airlineId, Long originAirportId,
                                 Long destinationAirportId, Set<TagDTO.tagResponse> tags,  List seatInventories) implements Serializable {


    }


    public record flightAirportView(Long flightId, String number, OffsetDateTime arrivalTime,
                                    OffsetDateTime departureTime, AirlineDTO.airlineFlightView airline, Set<TagDTO.tagResponse> tags) implements Serializable {}

    public record flightAirlineView(Long flightId, String number, OffsetDateTime arrivalTime,
                                    OffsetDateTime departureTime, Set<TagDTO.tagResponse> tags) implements Serializable {}


}
