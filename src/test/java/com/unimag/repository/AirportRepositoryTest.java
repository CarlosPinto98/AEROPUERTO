package com.unimag.repository;


import com.unimag.entidades.Airport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;


class AirportRepositoryTest extends AbstractRepositoryPSQL{

    @Autowired
    private AirportRepository airportRepository ;

    @Test
    @DisplayName("Buscar aeropuerto por codigo")
    void findByCode() {
        Airport airport = new Airport();
        airport.setCode("1L");
        airport.setName("Aeropuerto whose");
        airportRepository.save(airport);

        Optional<Airport> foundAirport = airportRepository.findByCode("BOGOTA");

        assertThat(foundAirport).isPresent();
        assertThat(foundAirport.get().getCode()).isEqualTo("BOGOTA");
        assertThat(foundAirport.get().getName()).isEqualTo("El Dorado International Airport");
    }

    @Test
    @DisplayName("No debe encontrar aeropuerto con código inexistente")
    void findByCodeNotExist() {
        Optional<Airport> found = airportRepository.findByCode("XXX");

        assertThat(found).isNotPresent();
    }
}