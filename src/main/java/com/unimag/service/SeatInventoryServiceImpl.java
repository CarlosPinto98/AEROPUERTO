package com.unimag.service;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Flight;
import com.unimag.entidades.SeatInventory;
import com.unimag.mappers.SeatlInventoryMapper;
import com.unimag.repository.SeatInventoryRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;



@Component
@AllArgsConstructor
@Transactional

public class SeatInventoryServiceImpl  implements SeatIventoryService {

    private final SeatInventoryRepository seatInventoryRepository;

    @Override
    public SeatInventoryDTO.seatInventoryDtoResponse create(Flight flight, SeatInventoryDTO.seatInventoryCreateRequest inventoryCreateRequest) {
        SeatInventory seatInventory = SeatlInventoryMapper.toEntity(inventoryCreateRequest);
        seatInventory.setFlight(flight);
        seatInventoryRepository.save(seatInventory);
        return SeatlInventoryMapper.toDTO(seatInventory);
    }

    @Override
    public SeatInventoryDTO.seatInventoryDtoResponse find(Long id) {
        var s = findSeatInventoryObject(id);
        return SeatlInventoryMapper.toDTO(s);
    }

    @Override
    public SeatInventory findSeatInventoryObject(Long id) {

        var s = seatInventoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "SeatInventory with id " + id + " not found."
        ));
        return s;
    }

    @Override
    public SeatInventoryDTO.seatInventoryDtoResponse update(Long id, SeatInventoryDTO.seatInventoryUpdateRequest updateRequest) {
        var seatInventory = findSeatInventoryObject(id);
        SeatlInventoryMapper.path(seatInventory, updateRequest);
        seatInventoryRepository.save(seatInventory);
        return SeatlInventoryMapper.toDTO(seatInventory);
    }

    @Override
    public SeatInventoryDTO.seatInventoryDtoResponse update(SeatInventory entity, SeatInventoryDTO.seatInventoryUpdateRequest updateRequest) {
        SeatlInventoryMapper.path(entity, updateRequest);
        seatInventoryRepository.save(entity);
        return SeatlInventoryMapper.toDTO(entity);
    }

    @Override
    public List<SeatInventoryDTO.seatInventoryDtoResponse> findAll() {
        return seatInventoryRepository.findAll().stream().map(SeatlInventoryMapper::toDTO).toList();
    }

    @Override
    public void delete(Long id) {
        var p = findSeatInventoryObject(id);
        seatInventoryRepository.delete(p);
    }
}
