package com.unimag.service;

import com.unimag.DTO.AirlineDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AirlineService {

    AirlineDTO.airlineUpdateRequest create(AirlineDTO.airlineCreateRequest request);
    AirlineDTO.airlineUpdateRequest get(Long id);
    AirlineDTO.airlineUpdateRequest getByCode(Long code);
    Page<AirlineDTO.airlineUpdateRequest> lis(Pageable pageable);
    AirlineDTO.airlineUpdateRequest update(Long id, AirlineDTO.airlineUpdateRequest request);
    void delete(Long id);
}
