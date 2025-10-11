package com.unimag.mappers;


import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.entidades.PassengerProfile;
import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface PassengerProfileMapper {


    @Mapping(target = "phoneNumber", source = "phone")
    @Mapping(target = "passengerProfileID", source = "id")
    PassengerProfileDTO toDTO(PassengerProfile passengerProfile);

    PassengerProfileDTO.passengerProfileResponse toResponse(PassengerProfile profile);


    @Mapping(target = "phone", source = "phoneNumber")
    PassengerProfile toEntity(PassengerProfileDTO.passengerProfileCreateRequest request);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phone", source = "phoneNumber" )
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(PassengerProfileDTO.passengerProfileUpdateRequest passengerProfileDTO, @MappingTarget PassengerProfile passengerProfile);
}
