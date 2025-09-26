package com.unimag.repository;

import com.unimag.entidades.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AirportRepository extends JpaRepository<Airport,Long> {

    //- Recupera un aeropuerto por su código IATA (p. ej., “BOG”).

    @Query("SELECT a " +
            "FROM Airport a " +
            "WHERE a.code = :code")

    Optional<Airport> findByCode(String code);
}
