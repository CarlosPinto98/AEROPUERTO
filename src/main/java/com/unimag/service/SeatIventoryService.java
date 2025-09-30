package com.unimag.service;

import com.unimag.DTO.SeatInventoryDTO.*;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;

import java.util.List;

public interface SeatIventoryService {

    seatInventoryDtoResponse create(Flight flight, seatInventoryCreateRequest inventoryCreateRequest);
    seatInventoryDtoResponse find(Long id);
    SeatInventory findSeatInventoryObject(Long id);
    seatInventoryDtoResponse update(Long id, seatInventoryUpdateRequest updateRequest);
    seatInventoryDtoResponse update(SeatInventory entity,seatInventoryUpdateRequest updateRequest);
    List<seatInventoryDtoResponse> findAll();
    void delete(Long id);
}
