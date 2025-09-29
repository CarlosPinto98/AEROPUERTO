package com.unimag.service;

import com.unimag.DTO.FlightDTO.*;
import com.unimag.entidades.Flight;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.FlightMapper;

import com.unimag.repository.FlightRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Transactional

public class FlightServiceImpl implements FlightService{

    private final FlightRepository flightRepository;

    @Override
    public flightResponse create(flightCreateRequest req) {
        Flight flightSave = flightRepository.save(FlightMapper.ToEntity(req));
        return FlightMapper.ToResponse(flightSave);
    }

    @Override
    public flightResponse get(Long id) {
        return null;
    }


    @Override
    public Page<flightResponse> list(Pageable pageable) {
        return flightRepository.findAll(pageable).map(FlightMapper::ToResponse);
    }


    @Override
    public flightResponse update(Long id, flightUpdateRequest req) {
        Flight flight = flightRepository.findById(id).orElseThrow(()-> new NotFoundException("Flight not found"));
        if(req.number() != null) flight.setNumber(req.number());
        if(req.departureTime() != null) flight.setDepartureTime(req.departureTime());
        if(req.arrivalTime() != null) flight.setArrivalTime(req.arrivalTime());
        Flight updated = flightRepository.save(flight);
        return FlightMapper.ToResponse(updated);
    }

    @Override
    public void delete(Long id) {
        flightRepository.deleteById(id);
    }
}
