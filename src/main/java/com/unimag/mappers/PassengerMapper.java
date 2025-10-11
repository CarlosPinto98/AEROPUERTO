package com.unimag.mappers;


import com.unimag.DTO.PassengerDTO;
import com.unimag.entidades.Passenger;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PassengerProfileMapper.class})
public interface PassengerMapper {

    PassengerDTO toDTO(PassengerDTO profile);

    @Mapping(target = "profile", ignore = true)
    @Mapping(target = "id", ignore = true)
    Passenger toEntity(PassengerDTO.passengerCreateRequest passengerCreateRequest);

    PassengerDTO.passengerResponse toResponse(Passenger passenger);

    @Mapping(target ="passengerProfile" ,source = "profile")
    PassengerDTO.passengerResponse toDTO(Passenger entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "profile", ignore = true)
    void updateEntity( @MappingTarget Passenger passenger, PassengerDTO.passengerUpdateRequest updateRequest);


}
