package com.unimag.service;

import com.unimag.DTO.AirportDTO;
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
    public AirportDTO.AirportResponse create(AirportDTO.AirportCreateRequest request) {
        Airport airportSave = repository.save(AirportMapper.toEntity(request));
        return AirportMapper.ToResponse(airportSave);
    }

    @Override
    public AirportDTO.AirportResponse get(Long id) {
        return repository.findById(id)
                .map(AirportMapper::ToResponse)
                .orElseThrow(() -> new NotFoundException("Airport %d not found".formatted(id)));
    }

    @Override
    public AirportDTO.AirportResponse get(String code) {
        return repository.findByCode(code)
                .map(AirportMapper::ToResponse)
                .orElseThrow(() -> new NotFoundException("Airport %s not found".formatted(code)));
    }

    @Override
    public List<AirportDTO.AirportResponse> list() {
        return repository.findAll()
                .stream().map(AirportMapper::ToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AirportDTO.AirportResponse> list(String code) {
        return repository.findAll()
                .stream().map(AirportMapper::ToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportDTO.AirportResponse update(Long id, AirportDTO.AirportUpdateRequest request) {
        Airport airport = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Airport %d not found".formatted(id)));
        // Actualizar campos si no son nulos
        if (request.name() != null) airport.setName(request.name());
        if (request.code() != null) airport.setCode(request.code());
        if (request.city() != null) airport.setCity(request.city());

        Airport updated = repository.save(airport);
        return AirportMapper.ToResponse(updated);

    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);

    }
}
