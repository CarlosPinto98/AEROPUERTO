package com.unimag.service;

import com.unimag.DTO.AirlineDTO.*;
import com.unimag.DTO.AirportDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.repository.AirlineRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.unimag.mappers.ArlineMapper;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;


@Service
@RequiredArgsConstructor
@Transactional

public class AirlineServiceImpl implements AirlineService {

    private  final AirlineRepository airlineRepository;
    private final ArlineMapper Mapper;

    @Override
    public AirportDTO.AirportResponse create(airlineCreateRequest request) {
        Airport entity = Mapper.toEntity(request);
        Airline saved = airlineRepository.save(null);
        return Mapper.toDTO(saved);

    }

    @Override
    public AirportDTO.AirportResponse get(Long id) {
        return Mapper.toDTO(getByCode(id));
    }

    @Override
    public Airline getByCode(Long code) {
        return airlineRepository.findById(code).orElseThrow(()-> new EntityNotFoundException("Airline with id " + id + " not found"));
    }

    @Override
    public List<AirportDTO.AirportResponse> lis(Pageable pageable) {
        return airlineRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public AirportDTO.AirportResponse update(Long id, airlineUpdateRequest request) {
        Airline entity = airlineRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airline not found"));

        Mapper.updateEntity(entity, request);
        Airline updated = airlineRepository.save(entity);

        return Mapper.toDTO(updated);

    }

    @Override
    public void delete(Long id) {
        airlineRepository.deleteById(id);
    }

}
