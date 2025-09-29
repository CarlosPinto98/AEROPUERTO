package com.unimag.service;

import com.unimag.DTO.AirportDTO;

import java.util.List;

public interface AirportService {

    AirportDTO.AirportResponse create(AirportDTO.AirportCreateRequest request);
    AirportDTO.AirportResponse get(Long id);
    AirportDTO.AirportResponse get(String code);
    List<AirportDTO.AirportResponse> list();
    List<AirportDTO.AirportResponse> list(String code);
    AirportDTO.AirportResponse update(Long id, AirportDTO.AirportUpdateRequest request);
    void delete(Long id);
}
