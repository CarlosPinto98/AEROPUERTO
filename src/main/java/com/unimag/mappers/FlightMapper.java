package com.unimag.mappers;

import com.unimag.DTO.FlightDTO;
import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.DTO.TagDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.entidades.Flight;
import com.unimag.entidades.Tag;
import com.unimag.repository.AirlineRepository;
import com.unimag.repository.AirportRepository;
import com.unimag.repository.FlightRepository;
import com.unimag.repository.TagRepository;
import jakarta.persistence.EntityNotFoundException;


import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

public class FlightMapper {

    private FlightRepository flightRepository;
    private AirlineRepository airlineRepository;
    public AirportRepository airportRepository;
    public TagRepository tagRepository;


    public Flight toEntity(FlightDTO.flightCreateRequest createRequest) {
        if (createRequest == null) return null;
        Airline foundAirline = airlineRepository.findById(createRequest.airlineId()).orElseThrow(() -> new EntityNotFoundException("Aerolinea con id: " + createRequest.airlineId() + " no encontrado"));
        Airport foundOriginAirport = airportRepository.findById(createRequest.originAirportId()).orElseThrow(()-> new EntityNotFoundException("Aeropuerto de origen no encontrado"));
        Airport foundDestinationAirport = airportRepository.findById(createRequest.destinationAirportId()).orElseThrow(()-> new EntityNotFoundException("Aeropuerto de origen no encontrado"));
        Set<Tag> tags = createRequest.tagsId().stream()
                .map(tagId -> tagRepository.findById(tagId)
                        .orElseThrow(() -> new NoSuchElementException("Tag con ID " + tagId + " no encontrado.")))
                .collect(Collectors.toSet());


        Flight flight = Flight.builder()
                .number(createRequest.number())
                .arrivalTime(createRequest.arrivalTime())
                .departureTime(createRequest.departureTime())
                .airline(foundAirline)
                .originaAirport(foundOriginAirport)
                .destinationAirport(foundDestinationAirport)
                .tags(tags)
                .build();

        return flight;
    }

    public Flight updateEntity(FlightDTO.flightUpdateRequest updateRequest) {
        if (updateRequest == null) return null;
        Flight foundFlight = flightRepository.findById(updateRequest.flightId()).orElseThrow(()-> new EntityNotFoundException("Flight con id: " + updateRequest.flightId() + " no encontrado"));
        if(updateRequest.number() != null) foundFlight.setNumber(updateRequest.number());
        if (updateRequest.arrivalTime() != null) foundFlight.setArrivalTime(updateRequest.arrivalTime());
        if (updateRequest.departureTime() != null) foundFlight.setDepartureTime(updateRequest.departureTime());
        if (updateRequest.airlineId() != null) {
            Airline foundAirline = airlineRepository.findById(updateRequest.airlineId()).orElseThrow(() -> new EntityNotFoundException("Aerolinea con id: " + updateEntity().getAirline() + " no encontrado"));
            foundFlight.setAirline(foundAirline);
        }
        if (updateRequest.originAirportId() != null) {
            Airport foundOriginAirport = airportRepository.findById(updateRequest.originAirportId()).orElseThrow(()-> new EntityNotFoundException("Aeropuerto de origen no encontrado"));
            foundFlight.setOriginaAirport(foundOriginAirport);
        }
        if (updateRequest.destinationAirportId() != null) {
            Airport foundDestinationAirport = airportRepository.findById(updateEntity().getDestinationAirport().getId(),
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




    public FlightDTO.flightResponse toResponse(Flight flight) {
        if (flight == null) return null;

        Set<TagDTO.tagResponse> tagResponses = flight.getTags().stream()
                .map(tag -> new TagDTO.tagResponse(tag.getId(), tag.getName()))
                .collect(Collectors.toSet());

        List<SeatInventoryDTO.seatInventoryDtoResponse> seatInventoryResponses = flight.getSeatInventories().stream()
                .map(seat -> new SeatInventoryDTO.seatInventoryDtoResponse(
                        seat.getId(),
                        //seat.getNumber(),
                        seat.getCabin(),
                        //seat.isAvailable()
                ))
                .collect(Collectors.toList());

        return new FlightDTO.flightResponse(
                flight.getId(),
                flight.getNumber(),
                flight.getArrivalTime(),
                flight.getDepartureTime(),
                flight.getAirline().getId(),
                flight.getOriginaAirport().getId(),
                flight.getDestinationAirport().getId(),
                tagResponses,
                seatInventoryResponses
        );
    }


    }
}
