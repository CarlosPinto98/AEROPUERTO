package com.unimag.service;

import com.unimag.DTO.AirlineDTO;
import com.unimag.entidades.Airline;
import com.unimag.exception.NotFoundException;
import com.unimag.repository.AirlineRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.unimag.mappers.ArlineMapper;



@Service
@RequiredArgsConstructor
@Transactional

public class AirlineServiceImpl implements AirlineService {

    private  AirlineRepository repository;

    @Override
    public AirlineDTO.airlineUpdateRequest create(AirlineDTO.airlineCreateRequest request) {
        Airline airlineSave = repository.save(ArlineMapper.toEntity(request));
        return ArlineMapper.ToResponse(airlineSave);
    }

    @Override
    public AirlineDTO.airlineUpdateRequest get(Long id) {
        return repository.findById(id)
                .map(ArlineMapper::ToResponse)
                .orElseThrow(() -> new NotFoundException("Airline %d not found".formatted(id)));
    }

    @Override
    public AirlineDTO.airlineUpdateRequest getByCode(Long code) {
        return repository.findById(code)
                .map(ArlineMapper::ToResponse)
                .orElseThrow(() -> new NotFoundException("Airline %s not found".formatted(code)));
    }

    @Override
    public Page<AirlineDTO.airlineUpdateRequest> lis(Pageable pageable) {
        return repository.findAll(pageable)
                .map(ArlineMapper::ToResponse);
    }

    @Override
    public AirlineDTO.airlineUpdateRequest update(Long id, AirlineDTO.airlineUpdateRequest request) {
        Airline airline = repository.findById(id)
                .orElseThrow( () -> new NotFoundException("Airline %d not found".formatted(id)));

        if (request.name() != null) airline.setName(request.name());
        if (request.code() != null) airline.setCode(request.code());

        Airline update = repository.save(airline);
        return ArlineMapper.ToResponse(update);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

}
