package com.unimag.repository;


import com.unimag.entidades.Airline;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;


import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;


class AirlineRepositoryTest extends AbstractRepositoryPSQL{

    @Autowired
    private AirlineRepository airlineRepository;

    @Test
    @DisplayName("Buscar por codigo existente zzz")
    void findByCodeIgnoreCase() {
        //Creamos y guardamos una aerolínea

        //Creamos y guardamos una aerolínea
        Airline airline = new Airline();
        airline.setCode("AA");
        airline.setName("American Airlines");
        airlineRepository.save(airline);

        //Buscamos la aerolínea por su código en minúsculas
        Optional<Airline> foundAirline = airlineRepository.findByCodeIgnoreCase("aa");

        //Verificamos que la aerolínea fue encontrada y sus datos coinciden
        assertThat(foundAirline).isPresent();
        assertThat(foundAirline.get().getCode()).isEqualTo("AA");


    }

}