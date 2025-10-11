package com.unimag.mappers;



import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.Mapping;


@Mapper(componentModel = "spring")
public interface SeatlInventoryMapper {


    @Mapping(target = "flightNumber", source = "flight")
    @Mapping(target = "seatInventoryId", source = "id")
    SeatInventory toEntity(SeatInventoryDTO.@Valid seatInventoryResponse createRequest);

    @Mapping(target = "flightNumber", source = "flight")
    @Mapping(target = "seatInventoryId", source = "id")
    SeatInventoryDTO.seatInventoryResponse toDTO(SeatInventory entity);

    default String mapFlightToNumber(Flight flight) {
        if (flight == null) {
            return null;
        }
        return flight.getNumber();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flight", ignore = true) // El servicio se encarga de flight
    void updateEntity(SeatInventoryDTO.seatInventoryUpdateRequest updateRequest, @MappingTarget SeatInventory entity);



}
