package com.unimag.DTO;



import jakarta.annotation.Nonnull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class BookingDTO {

    public record bookingCreateRequest(Long passengerId, Object o) implements Serializable{}
    public record bookingResponse(long id, OffsetDateTime createdAt, PassengerDTO.passengerResponse passenger, Object o) implements Serializable {}
    public record bookingUpdateRequest(String cabin, BigDecimal price, Integer segmentOrder)implements Serializable{}
    public record BookingCreateRequest(@Nonnull String cabin, @Nonnull BigDecimal price, @Nonnull Integer segmentOrder) implements Serializable { }
    public record BookingResponse(Long id, String cabin, BigDecimal price, Integer segmentOrder, Long booking_id, Long flight_id, String flight_number) implements Serializable{}

}
