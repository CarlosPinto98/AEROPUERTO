package com.unimag.mappers;

import com.unimag.DTO.AirlineDTO;

import com.unimag.entidades.Airline;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;



@Mapper(componentModel = "spring")
public interface ArlineMapper {


    AirlineDTO airlineToAirlineDTO(Airline airline); // Convierte Airline a AirlineDTO
    Airline airlineDTOToAirline(AirlineDTO airlineDTO); // Convierte AirlineDTO a Airline

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Void updateEntityFromRequest(AirlineDTO.airlineCreateRequest request, @MappingTarget Airline entity);
}
