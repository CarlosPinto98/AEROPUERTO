package com.unimag.mappers;

<<<<<<< HEAD
import com.unimag.DTO.AirlineDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Flight;
import com.unimag.repository.AirlineRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

=======
import com.unimag.DTO.AirlaneDTO;
import com.unimag.entidades.Airline;
import com.unimag.repository.AirlineRepository;
import org.springframework.stereotype.Component;

>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05

@Component

public class ArlineMapper {

<<<<<<< HEAD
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


=======
    private static AirlineRepository airlineRepository;

    public static boolean airlineToEntity(AirlaneDTO.airlineCreateRequest createRequest) {
        boolean check = false;
        if (createRequest.name() != null && !createRequest.name().isEmpty() && createRequest.code() != null && !createRequest.code().isEmpty()) {
            Airline airline = Airline.builder().name(createRequest.name()).code(createRequest.code()).build();
            repository.save(airline);
            check = true;
        }
        return check;
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
    }
}
