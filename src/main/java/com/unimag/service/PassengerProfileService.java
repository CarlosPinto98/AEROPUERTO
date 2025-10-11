package com.unimag.service;

import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.entidades.Passenger;
import com.unimag.entidades.PassengerProfile;

import java.util.List;

public interface PassengerProfileService {

    PassengerProfileDTO create(PassengerProfileDTO.passengerProfileCreateRequest createRequest);

    PassengerProfile createObject(PassengerProfileDTO.passengerProfileCreateRequest createRequest);
    PassengerProfileDTO findById(Long id);
    PassengerProfile get(Long id);
    PassengerProfileDTO update(Long id, PassengerProfileDTO.passengerProfileUpdateRequest updateRequest);
    PassengerProfileDTO update(PassengerProfile profile, PassengerProfileDTO.passengerProfileUpdateRequest updateRequest);
    List<PassengerProfileDTO.passengerProfileResponse> findAll();
    void delete(Long id);
    Passenger findPassenger(Long passengerID);
}
