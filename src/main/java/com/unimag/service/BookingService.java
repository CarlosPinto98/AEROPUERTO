package com.unimag.service;

import com.unimag.DTO.BookingDTO.*;
import com.unimag.entidades.BookingItem;
import com.unimag.entidades.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookingService {

    bookingResponse create(bookingCreateRequest req, Passenger passenger, List<BookingItem> items);
    bookingResponse get(Long id);
    Page<bookingResponse> list(Pageable pageable);
    bookingResponse update(Long id, bookingUpdateRequest req);
    void delete(Long id);


}
