package com.unimag.mappers;


import com.unimag.DTO.PassengerDTO;
import com.unimag.entidades.Passenger;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface PassengerMapper {

    PassengerDTO toDTO(PassengerDTO profile);

    Passenger toEntity(PassengerDTO.passengerProfileDto profile);
    PassengerDTO.passengerResponse toResponse(Passenger passenger);
   PassengerDTO.passengerResponse toResponseBasic(Passenger passenger);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(PassengerDTO passengerDTO, @MappingTarget Passenger passenger);


}
