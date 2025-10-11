package com.unimag.mappers;

import com.unimag.DTO.BookingItemDTO;

import com.unimag.entidades.Booking;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Flight;

import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface BookingItemMapper {


    BookingItemDTO.bookingItemReponse toResponse(BookingItem item);

    @Mapping(target = "bookingId", source = "booking")
    @Mapping(target = "flight", source = "flight")
    BookingItemDTO toDTO(BookingItem bookingItem);


    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "flight", ignore = true)
    BookingItem toEntity(BookingItemDTO.bookingItemCreateRequest createRequest);


    default Long mapBookingToId(Booking booking) {
        if (booking == null) {
            return null;
        }
        return booking.getId();
    }
    default Long mapFlightToId(Flight flight) {
        if (flight == null) {return null;}
        return flight.getId();
    }

    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "flight", ignore = true)
    void updateEntity(BookingItemDTO.bookingItemUpdateRequest bookingItemDTO, @MappingTarget BookingItem entity);



}
