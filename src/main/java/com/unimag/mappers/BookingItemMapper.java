package com.unimag.mappers;

import com.unimag.DTO.BookingItemDTO;

import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Flight;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;



@Mapper(componentModel = "spring")
public interface BookingItemMapper {

    // Convierte entidad BookingItem a DTO BookingItemDTO

    BookingItemDTO.bookingItemReponse toResponse(BookingItem item);
    BookingItemDTO toDTO(BookingItem bookingItem);

    // Convierte DTO BookingItemDTO a entidad BookingItem
    BookingItem toEntity(BookingItemDTO.bookingItemCreateRequest request, Flight flight);

    // Actualiza entidad BookingItem con datos del DTO sin sobreescribir campos nulos
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(BookingItemDTO bookingItemDTO, @MappingTarget BookingItem bookingItem);



}
