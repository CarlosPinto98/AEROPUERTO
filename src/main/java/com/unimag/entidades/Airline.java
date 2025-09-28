package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Airline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "airline",targetEntity = Flight.class)
    private List<Flight> flights;


    public void addFlight(Flight fli) {
        this.flights.add(fli);
    }



}
