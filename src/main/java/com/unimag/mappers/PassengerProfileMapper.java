package com.unimag.mappers;


import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.entidades.PassengerProfile;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;

import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;




@Mapper(componentModel = "spring")
public interface PassengerProfileMapper {

    PassengerProfileDTO toDTO(PassengerProfile passengerProfile);
    //PassengerProfileDTO INSTANCE = Mappers.getMapper(PassengerProfileMapper.class);

    PassengerProfileDTO.passengerProfileResponse toResponse(PassengerProfile profile);


    PassengerProfile toEntity(PassengerProfileDTO.passengerProfileCreateRequest request);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(PassengerProfileDTO passengerProfileDTO, @MappingTarget PassengerProfile passengerProfile);
}
