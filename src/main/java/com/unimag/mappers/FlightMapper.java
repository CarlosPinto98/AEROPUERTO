package com.unimag.mappers;


import com.unimag.DTO.FlightDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.entidades.Flight;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface FlightMapper {

    FlightDTO toDTO(Flight flight);

    Flight toEntity(FlightDTO.flightCreateRequest request, Airline airline, Airport origenAirport, Airport destinationAirport);
    Flight toEntity(FlightDTO flightDTO);
    FlightDTO.flightResponse toResponse(Flight flight);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(FlightDTO flightDTO, @MappingTarget Flight flight);

}

