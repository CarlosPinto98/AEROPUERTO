package com.unimag.service;


import com.unimag.DTO.PassengerDTO.*;

import com.unimag.entidades.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PassengerService {

    passengerResponse create(passengerCreateRequest passengerCreate);
    passengerResponse update(Long id, passengerCreateRequest passenger);
    passengerResponse delete(Long id);
    Page<passengerResponse> list(Pageable pageable);
    passengerResponse getByEmail(String email);
    passengerResponse get(Long id);

}
