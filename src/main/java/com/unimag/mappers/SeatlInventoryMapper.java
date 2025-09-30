package com.unimag.mappers;



import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.PassengerProfile;
import com.unimag.entidades.SeatInventory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;



@Mapper(componentModel = "spring")
public interface SeatlInventoryMapper {


    SeatInventoryDTO toDTO(SeatInventory seatInventory);


    SeatInventory toEntity(SeatInventoryDTO.seatInventoryCreateRequest createRequest);

    SeatInventoryDTO.seatInventoryDtoResponse toResponse(PassengerProfile profile);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(SeatInventoryDTO seatInventoryDTO, @MappingTarget SeatInventory seatInventory);


}
