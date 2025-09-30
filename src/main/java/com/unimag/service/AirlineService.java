package com.unimag.service;

import com.unimag.DTO.AirlineDTO.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AirlineService {

    airlineUpdateRequest create(airlineCreateRequest request);
    airlineUpdateRequest get(Long id);
    airlineUpdateRequest getByCode(Long code);
    Page<airlineUpdateRequest> lis(Pageable pageable);
    airlineUpdateRequest update(Long id, airlineUpdateRequest request);
    void delete(Long id);
}
