package com.unimag.service;

import com.unimag.DTO.AirlineDTO;
import com.unimag.DTO.AirportDTO.*;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.AirportMapper;
import com.unimag.repository.AirportRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor

public class AirportServiceImpl implements AirportService {

    public AirportRepository airportRepository;
    public AirportMapper airportMapper;


    @Override
    public AirlineDTO.airlineResponse create(AirportCreateRequest request) {
        Airline airport = airportMapper.toEntity(request);
        Airport savedAirport = airportRepository.save(airport);
        return airportMapper.toDTO(savedAirport);

    }

    @Override
    public AirlineDTO.airlineResponse get(Long id) {
        var a = airportRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Airport not found"));
        return airportMapper.toDTO(a);
    }

    @Override
    public AirportResponse get(String code) {
        return airportRepository.findByCode(code)
                .map((Airport airline) -> AirportMapper.toResponse(airline))
                .orElseThrow(() -> new NotFoundException("Airport %s not found".formatted(code)));
    }

    @Override
    public List<AirportResponse> list() {
        return airportRepository.findAll()
                .stream().map((Airport airline) -> AirportMapper.toResponse(airline))
                .collect(Collectors.toList());
    }

    @Override
    public List<AirportResponse> list(String code) {
        return airportRepository.findAll()
                .stream().map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirlineDTO.airlineResponse update(Long id, Airline request) {
        var a = airportRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Airport not found"));
        airportMapper.updateEntity(request,a);
        return airportMapper.toDTO(a);

    }

    @Override
    public void delete(Long id) {
        airportRepository.deleteById(id);

    }
}
