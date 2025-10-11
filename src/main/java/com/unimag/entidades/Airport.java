package com.unimag.entidades;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @OneToMany(mappedBy = "originAirport")
    private List<Flight> originFlights;

    @OneToMany(mappedBy = "destinationAirport")
    private List<Flight> destinationFlights;

    public void addFlightOrigin(Flight flight) {
        if (this.originFlights == null) {
            this.originFlights = new ArrayList<>();
        }
        originFlights.add(flight);
    }

    public void addFlightDestination(Flight flight) {
        if (this.destinationFlights == null) {
            this.destinationFlights = new ArrayList<>();
        }
        destinationFlights.add(flight);
    }

}
