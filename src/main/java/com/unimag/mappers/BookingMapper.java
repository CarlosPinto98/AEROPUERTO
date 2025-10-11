package com.unimag.mappers;


import com.unimag.DTO.BookingDTO;
import com.unimag.entidades.Booking;
import org.mapstruct.*;


@Mapper(componentModel = "spring", uses = {PassengerMapper.class, BookingItemMapper.class})
public interface BookingMapper {


    @Mapping(target = "bookingItems", source = "items")
    BookingDTO toDTO(Booking booking);

    @Mapping(target = "passenger", ignore = true)
    @Mapping(target = "items", ignore = true)
    Booking toEntity(BookingDTO.BookingCreateRequest bookingDTO);

    BookingDTO.bookingResponse toResponse(Booking booking);


    void updateEntity(BookingDTO bookingDTO, @MappingTarget Booking booking);

}
