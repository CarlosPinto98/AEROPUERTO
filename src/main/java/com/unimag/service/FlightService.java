package com.unimag.service;

import com.unimag.DTO.FlightDTO;
import com.unimag.DTO.FlightDTO.*;
import com.unimag.entidades.Flight;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface FlightService {

    FlightDTO create(flightCreateRequest createRequest);
    Flight getFlight(Long id);
    List<FlightDTO> list(Pageable pageable);
    FlightDTO update(Long id, flightUpdateRequest updateRequest);
    void delete(Long id);
    FlightDTO find(Long id);
    Flight getFlightObject(Long id);
}
