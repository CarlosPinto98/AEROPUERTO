package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;


import java.util.HashSet;
import java.util.Set;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "Tags")

public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToMany(mappedBy = "tags", targetEntity = Flight.class)
    private Set<Flight> flights;

    public void  addFlight(Flight flight) {
        if (this.flights == null) {
            this.flights = new HashSet<>();
        }
        this.flights.add(flight);
    }
}
