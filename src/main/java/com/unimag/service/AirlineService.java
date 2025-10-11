package com.unimag.service;

import com.unimag.DTO.AirlineDTO.*;
import com.unimag.DTO.AirportDTO;
import com.unimag.entidades.Airline;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AirlineService {

    AirportDTO.AirportResponse create(airlineCreateRequest request);
    AirportDTO.AirportResponse get(Long id);
    Airline getByCode(Long code);
    List<AirportDTO.AirportResponse> lis(Pageable pageable);
    AirportDTO.AirportResponse update(Long id, airlineUpdateRequest request);
    void delete(Long id);
}
