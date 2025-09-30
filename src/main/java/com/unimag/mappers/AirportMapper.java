package com.unimag.mappers;

import com.unimag.DTO.AirportDTO;

import com.unimag.entidades.Airline;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface AirportMapper {
    AirportDTO.AirportResponse toResponse(Airline airline);
    Airline toEntity(AirportDTO.AirportCreateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Void updateEntityFromRequest(AirportDTO.AirportCreateRequest request, @MappingTarget Airline entity);

}
