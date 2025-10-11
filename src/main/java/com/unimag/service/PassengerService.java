package com.unimag.service;

import com.unimag.DTO.PassengerDTO.*;

import com.unimag.mappers.PassengerProfileMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Mapper(componentModel = "spring", uses = {PassengerProfileMapper.class})
public interface PassengerService {

    static passengerResponse create(passengerCreateRequest passengerCreate);
    passengerResponse update(Long id, passengerUpdateRequest updateRequest);
    void delete(Long id);
    Page<passengerResponse> list(Pageable pageable);
    passengerResponse get(Long id);
    passengerResponse getByEmail(String email);
}
