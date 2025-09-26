package com.unimag.repository;

import com.unimag.entidades.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AirlineRepository extends JpaRepository<Airline,Long> {

    // - Recupera una aerolínea por su código IATA (p. ej., “AV”).

    @Query("SELECT a " +
            "FROM Airline a " +
            "WHERE a.code = :code")

    Optional<Airline> findByCodeIgnoreCase(String code);


}
