package com.unimag.mappers;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;
<<<<<<< HEAD
import com.unimag.repository.FlightRepository;
import com.unimag.repository.SeatInventoryRepository;
=======
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class SeatlInventoryMapper {

<<<<<<< HEAD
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

=======
//    private SeatInventoryRepository seatInventoryRepository;
//    private FlightRepository flightRepository;
//
//    public SeatInventoryRepository toEntity(SeatInventoryDTO.seatInventoryCreateRequest createRequest){
//        FlightRepository foundFlight = flightRepository.findById(createRequest.flightId())
//                .orElseThrow(() -> new EntityNotFoundException("Vuelo con el ID: " + createRequest.flightId() + "no encontrado"));
//
//        SeatInventoryRepository seatInventory = new SeatInventoryRepository().builder().availableSeats(createRequest.availableSeats()).totalSeats(createRequest.totalSeats()).cabin(createRequest.cabin()).flight(foundFlight).build();
//        return seatInventoryRepository.save(seatInventory);
//    }
//
//    public boolean updateSeatInventory(SeatInventoryDTO.seatInventoryUpdateRequest updateRequest){
//        FlightRepository foundFlight = flightRepository.findById(updateRequest.flightID())
//                .orElseThrow(() -> new EntityNotFoundException("El vuelo con el ID: " + updateRequest.flightID() + "no fue encontrado"));
//        // Continuar, ahora se evalua si cada parametro que entra es diferente a null, si lo es se edita esa informacion en el objeto
//    }
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05

}
