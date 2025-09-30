package com.unimag.service;

import com.unimag.DTO.AirportDTO.*;
import com.unimag.entidades.Airport;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.AirportMapper;
import com.unimag.repository.AirportRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor

public class AirportServiceImpl implements AirportService {

    private final AirportRepository repository;

    @Override
    public AirportResponse create(AirportCreateRequest request) {
        Airport airportSave = repository.save(AirportMapper.toEntity(request));
        return AirportMapper.toResponse(airportSave);
    }

    @Override
    public AirportResponse get(Long id) {
        return repository.findById(id)
                .map(AirportMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Airport %d not found".formatted(id)));
    }

    @Override
    public AirportResponse get(String code) {
        return repository.findByCode(code)
                .map(AirportMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Airport %s not found".formatted(code)));
    }

    @Override
    public List<AirportResponse> list() {
        return repository.findAll()
                .stream().map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AirportResponse> list(String code) {
        return repository.findAll()
                .stream().map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportResponse update(Long id, AirportUpdateRequest request) {
        Airport airport = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Airport %d not found".formatted(id)));
        // Actualizar campos si no son nulos
        if (request.name() != null) airport.setName(request.name());
        if (request.code() != null) airport.setCode(request.code());
        if (request.city() != null) airport.setCity(request.city());

        Airport updated = repository.save(airport);
        return AirportMapper.toResponse(updated);

    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);

    }
}
