package com.unimag.mappers;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;
import com.unimag.repository.FlightRepository;
import com.unimag.repository.SeatInventoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class SeatlInventoryMapper {

    private SeatInventoryRepository seatInventoryRepository;
    private FlightRepository flightRepository;


    public SeatInventory toEntity(SeatInventoryDTO.seatInventoryCreateRequest request) {
        if (request == null) return null;

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new EntityNotFoundException("Vuelo con id: " + request.flightId() + " no encontrado"));

        return SeatInventory.builder()
                .totalSeats(request.totalSeats())
                .availableSeats(request.availableSeats())
                .cabin(request.cabin())
                .flight(flight)
                .build();
    }


    public SeatInventory toUpdatedEntity(SeatInventoryDTO.seatInventoryUpdateRequest request) {
        if (request == null) return null;

        SeatInventory existingInventory = seatInventoryRepository.findById(request.seatInventoryId())
                .orElseThrow(() -> new EntityNotFoundException("SeatInventory con id: " + request.seatInventoryId() + " no encontrado"));

        Flight flight = flightRepository.findById(request.flightID())
                .orElseThrow(() -> new EntityNotFoundException("Vuelo con id: " + request.flightID() + " no encontrado"));

        existingInventory.setTotalSeats(request.totalSeats());
        existingInventory.setAvailableSeats(request.availableSeats());
        existingInventory.setCabin(request.cabin());
        existingInventory.setFlight(flight);

        return existingInventory;
    }

    public SeatInventoryDTO.seatInventoryDtoResponse toResponse(SeatInventory seatInventory) {
        if (seatInventory == null) return null;

        return new SeatInventoryDTO.seatInventoryDtoResponse(
                seatInventory.getId(),
                seatInventory.getTotalSeats(),
                seatInventory.getAvailableSeats(),
                seatInventory.getCabin()
        );
    }


}
