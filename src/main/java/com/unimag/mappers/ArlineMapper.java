package com.unimag.mappers;

import com.unimag.DTO.AirlineDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Flight;
import com.unimag.repository.AirlineRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;


@Component

public class ArlineMapper {

    private  AirlineRepository airlineRepository;

    public Airline toEntity(AirlineDTO.airlineCreateRequest createRequest) {
        Airline airline = Airline.builder().name(createRequest.name()).code(createRequest.code()).build();
        return airline;
    }

    public Airline updateEntity(AirlineDTO.airlineUpdateRequest updateRequest) {
        Airline foundAirline = airlineRepository.findById(updateRequest.airlineId()).orElseThrow(() -> new EntityNotFoundException("Aerolinea con id: " + id + " no encontrado"));

        if (updateRequest.name() != null) {
            foundAirline.setName(updateRequest.name());
        }
        if (updateRequest.code() != null) {
            foundAirline.setCode(updateRequest.code());
        }
        return foundAirline;
    }

    public AirlineDTO.airlineDtoResponse toDTO(Long airlineId) {
        Airline foundAirline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new EntityNotFoundException("Aerolinea con id: " + airlineId + " no encontrado"));

        return new AirlineDTO.airlineDtoResponse(
                foundAirline.getId(),
                foundAirline.getName(),
                foundAirline.getCode(),
                getFlightDTOS(foundAirline.getFlights()) // ← paréntesis cerrado correctamente
        );
    }


    // Luego de que se tenga toDTO de flight se continua
    public List<Long> getFlightDTOS(List<Flight> flights) {
        if (flights == null || flights.isEmpty()) {
            return new ArrayList<>();
        }

        List<Long> flightIds = new ArrayList<>();
        for (Flight flight : flights) {
            flightIds.add(flight.getId());
        }
        return flightIds;


    }
}
