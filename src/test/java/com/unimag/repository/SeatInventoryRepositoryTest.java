package com.unimag.repository;

import com.unimag.entidades.Cabin;
import com.unimag.entidades.Flight;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.hamcrest.MatcherAssert.assertThat;

class SeatInventoryRepositoryTest extends AbstractRepositoryPSQL{

    @Autowired
    private SeatInventoryRepository seatInventoryRepository;

    @Autowired
    private FlightRepository flightRepository;

    private Flight createAndSaveFlight() {
        var flight = Flight.builder().build();
        return flightRepository.save(flight);
    }

    @Test
    @DisplayName("Inventario de asientos para cabina especifica")
    void findInventoryByFlightAndCabin() {

        Flight flight = createAndSaveFlight();
        var inventory = SeatInventoryRepository.builder().flight(flight).cabin(Cabin.ECONOMY).totalSeats(100).availableSeats(50).build();
        seatInventoryRepository.save(inventory);

        Optional<SeatInventoryRepository> foundInventory = seatInventoryRepository.findInventoryByFlightAndCabin(flight.getId(), Cabin.ECONOMY);

        assertThat(foundInventory).isPresent();
        assertThat(foundInventory.get().getFlight().getId()).isEqualTo(flight.getId());
        assertThat(foundInventory.get().getCabin).isEqualTo(Cabin.ECONOMY);
    }


    @Test
    @DisplayName("Verifica si Asientos disponibles >= min para ese vuelo y cabina")
    void existsBySeatIdAndCabinTypeGreaterThanMin() {

    }
        void shouldReturnTrueIfAvailableSeatsGreaterThanMin() {
            Flight flight = createAndSaveFlight();
            var inventory = SeatInventoryRepository.builder().flight(flight).cabin(Cabin.BUSINESS).totalSeats(30).availableSeats(20).build();
            seatInventoryRepository.save(inventory);

            Boolean hasEnoughSeats = seatInventoryRepository.existsBySeatIdAndCabinTypeGreaterThanMin(flight.getId(), Cabin.BUSINESS, 10
            );

            assertThat(hasEnoughSeats).isTrue();
    }
}