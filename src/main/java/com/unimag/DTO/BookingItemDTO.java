package com.unimag.DTO;

import com.unimag.entidades.Cabin;

import java.io.Serializable;
import java.math.BigDecimal;

public class BookingItemDTO {

<<<<<<< HEAD
    public record bookingItemCreateRequest(BigDecimal price, Integer segmentOrder, Cabin cabin, Long bookingId, Long flightId) implements Serializable {}
    public record bookingItemUpdateRequest(Long bookingItemsId,BigDecimal price, Integer segmentOrder, Cabin cabin, Long bookingId, Long flightId) implements Serializable{}
    public record bookingItemReponse(String number) implements Serializable {}
=======
    public record bookingItemCreateRequest(BigDecimal price, Integer segmentOrder, Cabin cabin, bookingDTO booking, flightDTO flight) implements Serializable {}
    public record bookingDTO(String code) implements Serializable{}
    public record flightDTO(String number) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
}
