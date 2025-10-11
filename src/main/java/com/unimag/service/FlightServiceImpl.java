package com.unimag.service;

import com.unimag.DTO.FlightDTO;
import com.unimag.DTO.FlightDTO.*;
import com.unimag.entidades.*;
import com.unimag.mappers.FlightMapper;

import com.unimag.repository.FlightRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
@Transactional

public class FlightServiceImpl implements FlightService{


    private final FlightRepository flightRepository;
    private final AirportServiceImpl airportService;
    private final AirlineServiceImpl airlineService;
    private final TagServiceImpl tagService;
    private final SeatInventoryServiceImpl seatInventoryService;
    private final FlightMapper flightMapper;



    @Override
    public Flight getFlight(Long id) {
        var f =  flightRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "flight with id: " + id + " not found"
        ));
        return f;
    }

    @Override
    public FlightDTO find(Long id) {
        return FlightMapper.toDTO(getFlightObject(id));
    }


    @Override
    public FlightDTO create(flightCreateRequest request) {

        var flight = flightMapper.toEntity(request);

        if (request.airlineId() != null) {
            Airline airline = airlineService.getByCode(request.airlineId());
            flight.setAirline(airline);
            airline.addFlight(flight);
        }

        if (request.originAirportId() != null) {
            Airport origin = airportService.get(request.originAirportId());
            flight.setOriginaAirport(origin);
            origin.addFlightOrigin(flight);
        }

        if (request.destinationAirportId() != null) {
            Airport destination = airportService.get(request.destinationAirportId());
            flight.setDestinationAirport(destination);
            destination.addFlightDestination(flight);
        }

        if (request.tagsId() != null) {
            Set<Tag> tags = request.tagsId().stream()
                    .map(id -> tagService.findTagByName(String.valueOf(id)))
                    .collect(Collectors.toSet());
            flight.setTags(tags);
            tags.forEach(tag -> tag.addFlight(flight));
        }

        List<SeatInventory> seatInventories = request.seatInventories.stream
                .map(seatInventoryService::create)
                .toList();
        flight.setSeatInventories(seatInventories);
        seatInventories.forEach(seat -> seat.setFlight(flight));

        Flight savedFlight = flightRepository.save(flight);
        return FlightMapper.toDTO(savedFlight);


    }

    @Override
    public List<FlightDTO> list(Pageable pageable) {
        return flightRepository.findAll().stream().map(FlightMapper::toDTO).toList();
    }


    @Override
    public FlightDTO update(Long id, flightUpdateRequest updateRequest) {
        Flight flight = getFlightObject(id);

        flightMapper.patch(updateRequest, flight);

        if (updateRequest.airlineId() != null) {
            Airline airline = airlineService.getByCode(updateRequest.airlineId());
            flight.setAirline(airline);
            airline.addFlight(flight);
        }

        if (updateRequest.originAirportId() != null) {
            Airport origin = airportService.get(String.valueOf(Long.valueOf(String.valueOf(updateRequest.originAirportId()))));
            flight.setOriginaAirport(origin);
            origin.addFlightOrigin(flight);
        }

        if (updateRequest.destinationAirportId() != null) {
            Airport destination = airportService.get(String.valueOf(Long.valueOf(String.valueOf(updateRequest.destinationAirportId()))));
            flight.setDestinationAirport(destination);
            destination.addFlightDestination(flight);
        }

        if (updateRequest.tagsId()!= null) {
            if (updateRequest.tagsId().isEmpty()) {
                flight.clearTags();
            } else {
                Set<Tag> tags = updateRequest.tagsId().stream().map((Long name) -> tagService.findTagByName(String.valueOf(name))).collect(Collectors.toSet());
                flight.setTags(tags);
                tags.forEach(tag -> tag.addFlight(flight));
            }
        }
        Flight updatedFlight = flightRepository.save(flight);
        return FlightMapper.toDTO(updatedFlight);
    }

    @Override
    public void delete(Long id) {
        flightRepository.deleteById(id);
    }


    @Override
    public Flight getFlightObject(Long id) {
        var f =  flightRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "flight with id: " + id + " not found"
        ));
        return f;
    }
}
