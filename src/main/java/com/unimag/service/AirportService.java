package com.unimag.service;

import com.unimag.DTO.AirlineDTO;
import com.unimag.DTO.AirportDTO.*;
import com.unimag.entidades.Airline;

import java.util.List;

public interface AirportService {

    AirlineDTO.airlineResponse create(AirportCreateRequest request);
    AirlineDTO.airlineResponse get(Long id);
    AirportResponse get(String code);
    List<AirportResponse> list();
    List<AirportResponse> list(String code);
    AirlineDTO.airlineResponse update(Long id, Airline request);
    void delete(Long id);
}
