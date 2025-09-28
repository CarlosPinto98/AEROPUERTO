package com.unimag.mappers;

import com.unimag.DTO.AirportDTO;
import com.unimag.entidades.Airport;
import com.unimag.repository.AirportRepository;
import jakarta.persistence.EntityNotFoundException;

public class AirportMapper {


    AirportRepository airportRepository;
    public Airport toEntity(AirportDTO.AirportCreateRequest createRequest) {
        return Airport.builder()
                .name(createRequest.name())
                .code(createRequest.code())
                .city(createRequest.city())
                .build();
    }


    public Airport updateEntity(AirportDTO.AirportUpdateRequest updateRequest) {
        if (updateRequest == null) return null;
        Airport foundAirport = airportRepository.findById(updateRequest.id()).orElseThrow(()-> new EntityNotFoundException("Airport id: " + updateRequest.id() + " no encontrado"));
        if (updateRequest.name() != null) foundAirport.setName( updateRequest.name());
        if (updateRequest.code() != null) foundAirport.setCode( updateRequest.code());
        if (updateRequest.city() != null) foundAirport.setCity( updateRequest.city());
        return foundAirport;
    }

    public AirportDTO.AirportResponse toDTO(Long id) {
        Airport foundAirport = airportRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Airport id: " + id + " no encontrado"));
        return new AirportDTO.AirportResponse(id, foundAirport.getName(), foundAirport.getCode(), foundAirport.getCity());

    }
}
