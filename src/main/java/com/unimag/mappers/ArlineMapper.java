package com.unimag.mappers;

import com.unimag.DTO.AirlineDTO;
import com.unimag.DTO.AirportDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import org.springframework.web.bind.annotation.Mapping;


@Mapper(componentModel = "spring",uses = {FlightMapper.class})
public interface ArlineMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flightsOrigin", ignore = true)
    @Mapping(target = "flightsDestination", ignore = true)
    Airport toEntity(AirlineDTO.airlineCreateRequest request);

    AirportDTO.AirportResponse toDTO(Airline entity);


    @Mapping(target = "flightsOrigin", ignore = true)
    @Mapping(target = "flightsDestination", ignore = true)
    AirportDTO.AirportResponse toDTOSimple(Airport entity);

    //AirportFlightView toFlightView(Airport airport);//lo uda mapstruct automaticamente en flight

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flightsOrigin", ignore = true)
    @Mapping(target = "flightsDestination", ignore = true)
    Void updateEntity(Airline request, @MappingTarget AirlineDTO.airlineUpdateRequest entity);
}
