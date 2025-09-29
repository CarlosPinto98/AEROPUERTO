package com.unimag.service;


import com.unimag.DTO.PassengerDTO;

import com.unimag.entidades.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PassengerService {

    PassengerDTO.passengerResponse create(PassengerDTO.passengerCreateRequest passengerCreate);
    PassengerDTO.passengerResponse update(Long id, PassengerDTO.passengerCreateRequest passenger);
    PassengerDTO.passengerResponse delete(Long id);
    Page<PassengerDTO.passengerResponse> list(Pageable pageable);
    PassengerDTO.passengerResponse getByEmail(String email);
    PassengerDTO.passengerResponse get(Long id);

}
