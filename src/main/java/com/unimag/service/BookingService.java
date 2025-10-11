package com.unimag.service;

import com.unimag.DTO.BookingDTO;
import com.unimag.DTO.BookingDTO.*;
import jakarta.validation.Valid;



public interface BookingService {

    public BookingDTO create(@Valid BookingCreateRequest createRequest);
    public BookingDTO get(Long id);
    //bookingResponse update(Long id, bookingUpdateRequest req);
    public void delete(Long id);



}
