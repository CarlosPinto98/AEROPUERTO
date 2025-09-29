package com.unimag.service;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;

import java.util.List;

public interface SeatIventoryService {

    SeatInventoryDTO.seatInventoryDtoResponse create(Flight flight, SeatInventoryDTO.seatInventoryCreateRequest inventoryCreateRequest);
    SeatInventoryDTO.seatInventoryDtoResponse find(Long id);
    SeatInventory findSeatInventoryObject(Long id);
    SeatInventoryDTO.seatInventoryDtoResponse update(Long id, SeatInventoryDTO.seatInventoryUpdateRequest updateRequest);
    SeatInventoryDTO.seatInventoryDtoResponse update(SeatInventory entity, SeatInventoryDTO.seatInventoryUpdateRequest updateRequest);
    List<SeatInventoryDTO.seatInventoryDtoResponse> findAll();
    void delete(Long id);
}
