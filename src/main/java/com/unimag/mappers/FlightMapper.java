package com.unimag.mappers;


import com.unimag.DTO.FlightDTO.*;

import com.unimag.DTO.TagDTO.*;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.entidades.Flight;
import com.unimag.entidades.Tag;
import com.unimag.repository.AirlineRepository;
import com.unimag.repository.AirportRepository;
import com.unimag.repository.FlightRepository;
import com.unimag.repository.TagRepository;
import jakarta.persistence.EntityNotFoundException;



import java.util.Collections;

import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

public class FlightMapper {

    private FlightRepository flightRepository;
    private AirlineRepository airlineRepository;
    public AirportRepository airportRepository;
    public TagRepository tagRepository;



    public static Flight ToEntity(flightCreateRequest createRequest) {

        return Flight.builder().number(createRequest.number()).build();

    }

    public Flight update(flightUpdateRequest updateRequest) {
        if (updateRequest == null) return null;
        Flight foundFlight = flightRepository.findById(updateRequest.flightId()).orElseThrow(()-> new EntityNotFoundException("Flight con id: " + updateRequest.flightId() + " no encontrado"));
        if(updateRequest.number() != null) foundFlight.setNumber(updateRequest.number());
        if (updateRequest.arrivalTime() != null) foundFlight.setArrivalTime(updateRequest.arrivalTime());
        if (updateRequest.departureTime() != null) foundFlight.setDepartureTime(updateRequest.departureTime());
        if (updateRequest.airlineId() != null) {
            Airline foundAirline = airlineRepository.findById(updateRequest.airlineId()).orElseThrow(() -> new EntityNotFoundException("Aerolinea con id: " + update().getAirline() + " no encontrado"));
            foundFlight.setAirline(foundAirline);
        }
        if (updateRequest.originAirportId() != null) {
            Airport foundOriginAirport = airportRepository.findById(updateRequest.originAirportId()).orElseThrow(()-> new EntityNotFoundException("Aeropuerto de origen no encontrado"));
            foundFlight.setOriginaAirport(foundOriginAirport);
        }
        if (updateRequest.destinationAirportId() != null) {//getDestinationFlights() != null) {
            Airport foundDestinationAirport = airportRepository.findById(update().getDestinationAirport().getId(),
                    foundFlight.getDestinationAirport()).orElseThrow(()-> new EntityNotFoundException("Aeropuerto de origen no encontrado"));
            foundFlight.setDestinationAirport(foundDestinationAirport);
        }
        if (updateRequest.tagsId() != null) {
            Set<Tag> tags = updateRequest.tagsId().stream()
                    .map(tagId -> tagRepository.findById(tagId)
                            .orElseThrow(() -> new NoSuchElementException("Tag con ID " + tagId + " no encontrado.")))
                    .collect(Collectors.toSet());
            foundFlight.setTags(tags);
        }
        return foundFlight;
    }




    public static flightResponse ToResponse(Flight flight) {
        Set<tagResponse> tagResponses = flight.getTags() == null ? Collections.emptySet() :
                flight.getTags().stream()
                        .map(tag -> new tagResponse(tag.getId(), tag.getName(), null))
                        .collect(Collectors.toSet());

        return new flightResponse(
                flight.getId(), flight.getNumber(), flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getAirline() != null ? flight.getAirline().getId() : null,
                flight.getOriginaAirport() != null ? Long.valueOf(flight.getOriginaAirport().getCode()) : null,
                flight.getDestinationAirport() != null ? Long.valueOf(flight.getDestinationAirport().getCode()) : null,
                tagResponses
        );



    }


    public static void path(Flight entity, flightUpdateRequest request ) {
        if (request.number() != null ) entity.setNumber(request.number());
        if (request.departureTime() != null ) entity.setDepartureTime(request.departureTime());
        if (request.arrivalTime() != null ) entity.setArrivalTime(request.arrivalTime());
    }

}

