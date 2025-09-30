package com.unimag.mappers;

import com.unimag.DTO.AirportDTO.*;
import com.unimag.entidades.Airport;
import com.unimag.repository.AirportRepository;
import jakarta.persistence.EntityNotFoundException;

import java.util.stream.Collectors;

public class AirportMapper {


    AirportRepository airportRepository;
    public static Airport toEntity(AirportCreateRequest createRequest) {
        return Airport.builder()
                .name(createRequest.name())
                .code(createRequest.code())
                .city(createRequest.city())
                .build();
    }


    public Airport updateEntity(AirportUpdateRequest updateRequest) {
        if (updateRequest == null) return null;
        Airport foundAirport = airportRepository.findById(updateRequest.id()).orElseThrow(()-> new EntityNotFoundException("Airport id: " + updateRequest.id() + " no encontrado"));
        if (updateRequest.name() != null) foundAirport.setName( updateRequest.name());
        if (updateRequest.code() != null) foundAirport.setCode( updateRequest.code());
        if (updateRequest.city() != null) foundAirport.setCity( updateRequest.city());
        return foundAirport;
    }

    public AirportResponse toDTO(Long id) {
        Airport foundAirport = airportRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Airport id: " + id + " no encontrado"));
        return new AirportResponse(id, foundAirport.getName(), foundAirport.getCode(), foundAirport.getCity());

    }

    public static  AirportResponse toResponse(Airport airport ) {
        return new AirportResponse(airport.getId(), airport.getCode(),
                airport.getName(), airport.getCity(),
                airport.getOriginFlights() == null ? null :
                        airport.getOriginFlights().stream().map(FlightMapper::ToResponse).collect(Collectors.toSet()).toString(),
                airport.getDestinationFlights() == null ? null:
                        airport.getDestinationFlights().stream().map(FlightMapper::ToResponse).collect(Collectors.toSet()).toString());

    }
}
