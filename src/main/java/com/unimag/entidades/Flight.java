package com.unimag.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

import java.util.List;
import java.util.Set;


@Data
@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name =  "Flights")

public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String number;

    @Column(nullable = false)
    private OffsetDateTime departureTime;

    @Column(nullable = false)
    private OffsetDateTime arrivalTime;

    @ManyToOne(targetEntity = Airline.class)
    @JoinColumn(name = "airlineId")
    private Airline airline;

    @OneToMany(mappedBy = "flight")
    private List<BookingItem>  bookingItems;


    @OneToMany(mappedBy = "flight")
    private List<SeatInventory>seatInventories;

    @OneToMany(mappedBy = "flight",targetEntity = BookingItem.class)
    @JoinColumn(name = "bookingItem_id")
    private List<BookingItem> items;


    @ManyToOne(optional = false)
    @JoinColumn(name = "originAirportId")
    private Airport originaAirport;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destinationAirportId")
    private Airport destinationAirport;


    @OneToMany(mappedBy = "flight",targetEntity = SeatInventory.class)
    private List<SeatInventory> seatlnventorysList;

    @ManyToMany(targetEntity = Tag.class)
    @JoinTable(name =  "Flight_tag", joinColumns =  @JoinColumn(name = "FlightId"), inverseJoinColumns = @JoinColumn(name = "tagId"))
    private Set<Tag> tags;

    public void addTag(Tag tag){
        this.tags.add(tag);
        tag.getFlights().add(this);
    }

    public void clearTags() {
        if (this.tags != null) {
            this.tags.forEach(tag -> tag.getFlights().remove(this));
            this.tags.clear();
        }
    }
}
