package com.unimag.service;


import com.unimag.DTO.BookingItemDTO;
import com.unimag.entidades.BookingItem;

import java.util.List;


public interface BookingItemService  {

    BookingItemDTO create(BookingItemDTO.bookingItemCreateRequest bookingItemCreateRequest);
    BookingItemDTO update(BookingItem bookingItem, BookingItemDTO.bookingItemUpdateRequest bookingItemUpdateRequest);
    void delete(Long id);
    BookingItem findBookingItem(Long id);
    List<BookingItemDTO> findAll();
}
