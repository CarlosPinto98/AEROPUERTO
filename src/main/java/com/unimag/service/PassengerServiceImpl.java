package com.unimag.service;

import com.unimag.DTO.PassengerDTO;
import com.unimag.entidades.Passenger;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.PassengerMapper;
import com.unimag.repository.PassengerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class PassengerServiceImpl implements  PassengerService {

    private final PassengerRepository repository;

    @Override
    public PassengerDTO.passengerResponse create(PassengerDTO.passengerCreateRequest passengerCreate) {
        Passenger passengerSave = repository.save(PassengerMapper.toEntity(passengerCreate));
        return null;
    }

    @Override
    public PassengerDTO.passengerResponse update(Long id, PassengerDTO.passengerCreateRequest passenger) {
        var m = repository.findById(id).orElseThrow(() -> new NotFoundException("Passenge no encontrado!!! ".formatted(id)));
        PassengerMapper.path(m,passenger);
        return PassengerMapper.toResponse(m);
    }
    
    @Override
    public PassengerDTO.passengerResponse delete(Long id) {
            Passenger passenger = repository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Passenger %d not found".formatted(id)));

            repository.deleteById(id);
            return PassengerMapper.toResponse(passenger);

    }

    @Override
    public Page<PassengerDTO.passengerResponse> list(Pageable pageable) {
            return repository.findAll(pageable).map(PassengerMapper::toResponse);
    }


    @Override
    public PassengerDTO.passengerResponse getByEmail(String email) {
        return repository.findPassengerByEmailIgnoreCase(email)
                .map(PassengerMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Passenger %d not encontrado".formatted(email)));
        }

    @Override
    public PassengerDTO.passengerResponse get(Long id) {
        Passenger passenger = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Passenger %d not found".formatted(id)));

        return PassengerMapper.toResponse(passenger);
    }


}


