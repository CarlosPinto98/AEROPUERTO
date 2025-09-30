package com.unimag.mappers;


import com.unimag.DTO.BookingDTO;
import com.unimag.entidades.Booking;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface BookingMapper {


    BookingDTO toDTO(Booking booking);

    Booking toEntity(BookingDTO bookingDTO);

    BookingDTO.bookingResponse toResponse(Booking booking);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(BookingDTO bookingDTO, @MappingTarget Booking booking);

}
