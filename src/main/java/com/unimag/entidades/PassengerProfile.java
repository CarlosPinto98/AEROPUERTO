package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;


@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class PassengerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String countryCode;

    @OneToOne(mappedBy = "profile",fetch = FetchType.EAGER)
    private Passenger passenger;


}
