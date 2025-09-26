package com.unimag.repository;

import com.unimag.entidades.Cabin;
import com.unimag.entidades.SeatInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SeatInventoryRepository extends JpaRepository<SeatInventory,Long> {

    // - obtiene el registro de inventario de asientos para una cabina específica de un vuelo.


    @Query("SELECT si " +
            "FROM SeatInventory si " +
            "WHERE si.flight.id = :flightId AND si.cabin = :cabinType")

    Optional<SeatInventory> findInventoryByFlightAndCabin(@Param("flightId") Long flightId, @Param("cabinType")Cabin cabinType);

    // - verifier si availableSeats >= min para ese vuelo y cabina

    @Query("SELECT COUNT(si) > 0 FROM SeatInventory si " +
            "WHERE si.flight.id = :flightId AND si.cabin = :cabinType AND si.availableSeats >= :min")

    boolean existsBySeatIdAndCabinTypeGreaterThanMin(@Param("flightId") Long flightId,
                           @Param("cabinType") Cabin cabinType,
                           @Param("minNum") int minNum);
}
