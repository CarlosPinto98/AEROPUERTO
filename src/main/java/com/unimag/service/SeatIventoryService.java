package com.unimag.service;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.DTO.SeatInventoryDTO.*;
import com.unimag.entidades.SeatInventory;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



public interface SeatIventoryService {

    seatInventoryResponse create(@Valid seatInventoryResponse inventoryCreateRequest);
    seatInventoryResponse get(Long id);
    SeatInventory findSeatInventoryObject(Long id);
    SeatInventoryDTO.seatInventoryResponse update(Long id, @Valid seatInventoryRequest updateRequest);
    seatInventoryResponse update(SeatInventory entity,seatInventoryUpdateRequest updateRequest);
    Page<seatInventoryResponse> list(Pageable pageable);
    void delete(Long id);
}
