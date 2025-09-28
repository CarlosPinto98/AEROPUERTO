package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String email;

    @OneToOne(optional  = false)
    @JoinColumn(name = "passengerProfileId")
    private PassengerProfile Profile;

    @OneToMany(mappedBy = "PassengerDTO",targetEntity = Booking.class)
    @Builder.Default
    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
        booking.setPassenger(this);
    }
}
