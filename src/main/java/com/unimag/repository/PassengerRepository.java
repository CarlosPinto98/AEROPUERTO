package com.unimag.repository;

import com.unimag.entidades.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.Optional;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    // BUSCAR UN PASAJERO POR EMAIL,IGNORANDO MAYUSCULAS/ MINUSCULAS

    @Query("SELECT p " +
            "FROM Passenger p " +
            "WHERE LOWER(p.email) = LOWER(:email)")

    Optional<Passenger>  findPassengerByEmailIgnoreCase(String email);


    // BUSCAR UN PASAJERO POR EMAIL, IGNORANDO MAYUSCULAS/ MINUSCULAS, PERO PRECARGA(FETCH)

    @Query("SELECT p " +
            "FROM Passenger p " +
            "LEFT JOIN FETCH p.Profile " +
            "WHERE LOWER(p.email) = LOWER(:email)")

    Optional<Passenger> indPassengerByEmailIgnoreCaseJPQL(@Param("email") String email);

}
