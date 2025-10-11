package com.unimag.service;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.DTO.SeatInventoryDTO.*;
import com.unimag.entidades.SeatInventory;
import com.unimag.mappers.SeatlInventoryMapper;
import com.unimag.repository.SeatInventoryRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;



@Component
@Transactional
@AllArgsConstructor

public class SeatInventoryServiceImpl  implements SeatIventoryService {
    @Override
    public seatInventoryResponse get(Long id) {
        return null;
    }

    @Override
    public Page<seatInventoryResponse> list(Pageable pageable) {
        return null;
    }

    private final SeatlInventoryMapper seatInventoryMapper;
    private final SeatInventoryRepository seatInventoryRepository;


    @Override
    public seatInventoryResponse create(@Valid seatInventoryResponse inventoryCreateRequest) {
        SeatInventory seatInventory = seatInventoryMapper.toEntity(inventoryCreateRequest);
        seatInventoryRepository.save(seatInventory);
        return seatInventoryMapper.toDTO(seatInventory);
    }


    @Override
    public SeatInventory findSeatInventoryObject(Long id) {

        var s = seatInventoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "SeatInventory with id " + id + " not found."
        ));
        return s;
    }

    @Override
    @Transactional
    public SeatInventoryDTO.seatInventoryResponse update(Long id, @Valid seatInventoryRequest updateRequest) {
        var seatInventory = findSeatInventoryObject(id);
        seatInventoryMapper.updateEntity(updateRequest,seatInventory);
        return seatInventoryMapper.toDTO(seatInventory);
    }

    @Override
    @Transactional
    public seatInventoryResponse update(SeatInventory entity, seatInventoryUpdateRequest updateRequest) {
        seatInventoryMapper.updateEntity(updateRequest, entity);
        return seatInventoryMapper.toDTO(entity);
    }

    public List<SeatInventoryDTO.seatInventoryResponse> findAll() {
        return seatInventoryRepository.findAll().stream().map(seatInventoryMapper::toDTO).toList();
    }

    @Override
    public void delete(Long id) {
        var p = findSeatInventoryObject(id);
        seatInventoryRepository.delete(p);
    }
}
