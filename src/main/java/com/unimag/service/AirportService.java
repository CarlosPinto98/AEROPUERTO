package com.unimag.service;

import com.unimag.DTO.AirportDTO.*;

import java.util.List;

public interface AirportService {

    AirportResponse create(AirportCreateRequest request);
    AirportResponse get(Long id);
    AirportResponse get(String code);
    List<AirportResponse> list();
    List<AirportResponse> list(String code);
    AirportResponse update(Long id, AirportUpdateRequest request);
    void delete(Long id);
}
