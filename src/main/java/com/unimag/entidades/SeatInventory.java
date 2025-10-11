package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.domain.Range;

@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class SeatInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Cabin cabin;

    private Integer totalSeats;
    private Integer availableSeats;

    @ManyToOne(targetEntity = Flight.class)
    @JoinColumn(name = "flightId")
    private Flight flight;


}
