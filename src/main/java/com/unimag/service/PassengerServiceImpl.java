package com.unimag.service;

import com.unimag.DTO.PassengerDTO.*;
import com.unimag.entidades.Passenger;
import com.unimag.entidades.PassengerProfile;
import com.unimag.mappers.PassengerMapper;
import com.unimag.repository.PassengerRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Component
@Transactional
@AllArgsConstructor

public class PassengerServiceImpl implements  PassengerService {

    private final PassengerRepository passengerRepository;
    private final PassengerMapper passengerMapper;
    private final PassengerProfileServiceImpl passengerProfileService;

    @Override
    public passengerResponse create(passengerCreateRequest createRequest) {
        Passenger passenger = passengerMapper.toEntity(createRequest);
        if (createRequest.passengerProfile() != null) {
            var profile =  passengerProfileService.createObject(createRequest.passengerProfile());
            passenger.setProfile(profile);
            profile.setPassenger(passenger);
        }
        var save = passengerRepository.save(passenger);
        return passengerMapper.toDTO(save);
    }

    @Override
    @Transactional
    public passengerResponse update(Long id, passengerUpdateRequest updateRequest) {
        var m = get(id);
        passengerMapper.updateEntity(m, updateRequest);
        if (updateRequest.passengerProfile() != null) {
            if (m.passengerProfile() == null) {
                m.setProfile(new PassengerProfile());
            }
            passengerProfileService.update(m.getProfile(), updateRequest.passengerProfile());
            return passengerMapper.toDTO(m);

        }
    }
    
    @Override
    public void delete(Long id) {
        var m = get(id);
        passengerRepository.delete(m);
    }

    @Override
    public Page<passengerResponse> list(Pageable pageable) {
        var passenger =  passengerRepository.findAll();
        return passenger.stream().map(passengerMapper::toDTO).toList();
    }




    @Override
    public passengerResponse get(Long id) {
        var pas =  passengerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Passenger with id " + id + " not found"));
        return pas;
    }

    @Override
    public passengerResponse getByEmail(String email) {
        return null;
    }

    @Override
    public passengerResponse find(Long id) {
        return passengerMapper.toDTO(get(id);
    }


}


