package com.unimag.repository;


import com.unimag.entidades.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;


import java.util.Optional;


public interface BookingRepository extends JpaRepository<Booking,Long> {
    //- pagina las reservas de un pasajero (match por email, ignorando caso) ordenadas por fecha
    //de creación descendente.

    @Query("SELECT b " +
            "FROM Booking b " +
            "JOIN b.passenger p " +
            "WHERE LOWER(p.email) = LOWER(:email) " +
            "ORDER BY b.createdAt DESC")
    Page<Booking> pageOfReservationAboutPassengerEmail(@Param("email") String email, Pageable pageable);

    // - trae una reserva por id precargando items, items.flight y passenger.

    @Query("SELECT b FROM Booking b " +
            "LEFT JOIN FETCH b.passenger " +
            "LEFT JOIN FETCH b.items bi " +
            "LEFT JOIN FETCH bi.flight " +
            "WHERE b.id = :id")

    Optional<Booking> findByIdWithDetails(@Param("bookingId") Long id);
}
