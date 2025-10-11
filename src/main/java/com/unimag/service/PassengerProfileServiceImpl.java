package com.unimag.service;

import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.entidades.Passenger;
import com.unimag.entidades.PassengerProfile;
import com.unimag.mappers.PassengerProfileMapper;
import com.unimag.repository.PassengerProfileRepository;
import com.unimag.repository.PassengerRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor

public class PassengerProfileServiceImpl implements PassengerProfileService {

    private final PassengerProfileRepository passengerProfileRepository;
    private final PassengerRepository passengerRepository;
    private final PassengerProfileMapper passengerProfileMapper;

    @Override
    public PassengerProfileDTO create(PassengerProfileDTO.passengerProfileCreateRequest createRequest) {
        var profile = passengerProfileMapper.toEntity(createRequest);
        return passengerProfileMapper.toDTO(passengerProfileRepository.save(profile));
    }

    @Override
    public PassengerProfile createObject(PassengerProfileDTO.passengerProfileCreateRequest createRequest) {
        var profile = passengerProfileMapper.toEntity(createRequest);
        profile =  passengerProfileRepository.save(profile);
        return profile;
    }

    @Override
    public PassengerProfileDTO findById(Long id) {
        var profile = get(id);
        return passengerProfileMapper.toDTO(profile);
    }

    @Override
    public PassengerProfile get(Long id) {
        PassengerProfile pro = passengerProfileRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "Profile with id " + id + " not found"
        ));
        return pro;
    }

    @Override
    @Transactional
    public PassengerProfileDTO update(Long id, PassengerProfileDTO.passengerProfileUpdateRequest updateRequest) {
        var profile = get(id);
        passengerProfileMapper.updateEntity(updateRequest, profile);
        return passengerProfileMapper.toDTO(profile);
    }

    @Override
    public PassengerProfileDTO update(PassengerProfile profile, PassengerProfileDTO.passengerProfileUpdateRequest updateRequest) {
        passengerProfileMapper.updateEntity(updateRequest, profile);
        return passengerProfileMapper.toDTO(profile);
    }

    @Override
    public List<PassengerProfileDTO.passengerProfileResponse> findAll() {
        var profiles = passengerProfileRepository.findAll();
        return profiles.stream().map(passengerProfileMapper::toDTO).toList();
    }

    @Override
    public void delete(Long id) {
        var profile = get(id);
        passengerProfileRepository.delete(profile);
    }

    @Override
    public Passenger findPassenger(Long passengerID) {
        return passengerRepository.findByid(passengerID).orElseThrow(() -> new EntityNotFoundException("PAsseneger not found"));
    }
}
