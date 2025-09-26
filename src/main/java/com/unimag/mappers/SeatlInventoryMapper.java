package com.unimag.mappers;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class SeatlInventoryMapper {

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

}
