package com.unimag.mappers;

import com.unimag.DTO.AirlaneDTO;
import com.unimag.entidades.Airline;
import com.unimag.repository.AirlineRepository;
import org.springframework.stereotype.Component;


@Component

public class ArlineMapper {

    private static AirlineRepository airlineRepository;

    public static boolean airlineToEntity(AirlaneDTO.airlineCreateRequest createRequest) {
        boolean check = false;
        if (createRequest.name() != null && !createRequest.name().isEmpty() && createRequest.code() != null && !createRequest.code().isEmpty()) {
            Airline airline = Airline.builder().name(createRequest.name()).code(createRequest.code()).build();
            repository.save(airline);
            check = true;
        }
        return check;
    }
}
