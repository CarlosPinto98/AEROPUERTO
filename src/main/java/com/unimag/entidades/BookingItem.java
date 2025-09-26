package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class BookingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Cabin cabin;

    private BigDecimal price;
    private Integer segmentOrder;


    @ManyToOne(targetEntity = Booking.class)
    @JoinColumn(name = "bookingId")
    private Booking booking;

    @ManyToOne(targetEntity = Flight.class)
    @JoinColumn(name = "flightId")
    private Flight flight;







}
