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


    public static SeatInventory toEntity(SeatInventoryDTO.seatInventoryCreateRequest createRequest){
        return SeatInventory.builder().totalSeats(createRequest.totalSeats()).availableSeats(createRequest.availableSeats()).cabin(createRequest.cabin()).build();
    }


    public static void path(SeatInventory entity,SeatInventoryDTO.seatInventoryUpdateRequest updateRequest){
        if (updateRequest.totalSeats() != null){
            entity.setTotalSeats(updateRequest.totalSeats());
        }
        if (updateRequest.availableSeats() != null){
            entity.setAvailableSeats(updateRequest.availableSeats());
        }
        if (updateRequest.cabin() != null){
            entity.setCabin(updateRequest.cabin());
        }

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

    public static SeatInventoryDTO.seatInventoryDtoResponse toDTO(SeatInventory entity){
        return new SeatInventoryDTO.seatInventoryDtoResponse(entity.getId(), entity.getTotalSeats(), entity.getAvailableSeats(), entity.getCabin(), entity.getFlight().getNumber());
    }


}
