package com.unimag.service;

import com.unimag.DTO.FlightDTO.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FlightService {

    flightResponse create(flightCreateRequest req);
    flightResponse get(Long id);
    Page<flightResponse> list(Pageable pageable);
    flightResponse update(Long id, flightUpdateRequest req);
    void delete(Long id);

}
