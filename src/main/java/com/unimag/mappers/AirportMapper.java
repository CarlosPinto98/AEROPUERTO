package com.unimag.mappers;

import com.unimag.DTO.AirlineDTO;
import com.unimag.DTO.AirportDTO;

import com.unimag.entidades.Airline;

import com.unimag.entidades.Airport;
import org.mapstruct.*;


@Mapper(componentModel = "spring",uses = FlightMapper.class)
public interface AirportMapper {
    static AirportDTO.AirportResponse toResponse(Airport airline);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flights", ignore = true)
    Airline toEntity(AirportDTO.AirportCreateRequest request);


    AirlineDTO.airlineResponse toDTO(Airport airline);

    //airlineFlightView toFlightView(Airline airline);

    @Mapping(target = "flights", ignore = true)
    Void updateEntity(@MappingTarget Airline entity, Airport request);

}
