package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();


    @ManyToOne(targetEntity = Passenger.class)
    @JoinColumn(name = "passengerId")
    private Passenger passenger;

    @OneToMany(mappedBy = "booking",targetEntity = BookingItem.class)
    private List<BookingItem> items;

    public void addBookingItem(BookingItem item) {
        this.items.add(item);
    }



}
