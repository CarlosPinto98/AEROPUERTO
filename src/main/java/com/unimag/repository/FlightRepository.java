package com.unimag.repository;


import com.unimag.entidades.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight,Long> {

    // - lista vuelos operados por una aerolínea (match por nombre).

    @Query("SELECT f " +
            "FROM Flight f " +
            "JOIN f.airline a " +
            "WHERE a.name = :airlineName")

    List<Flight> findByAirlineNameIgnoreCase(@Param("airlineName") String airlineName, Pageable pageable);

    // - busca vuelos por origen, destino y ventana de salida; con paginación.

    @Query("SELECT f " +
            "FROM Flight f " +
            "WHERE f.originaAirport.code = :origen " +
            "AND f.destinationAirport.code = :destino " +
            "AND f.departureTime BETWEEN :from AND :to")
    Page<Flight> findFlightsByOptionalOriginAndDestination(
            @Param("origen") String origen,
            @Param("destination") String destination,
            @Param("fechaInicio") OffsetDateTime fechaInicio,
            @Param("fechaSalida") OffsetDateTime fechaSalida, Pageable pageable

    );

    // - filtra por origen/destino (opcionales) y ventana de salida, precargando airline, origin,
    //destination, tags en una consulta lógica (evita N+1).

    @Query("SELECT DISTINCT f FROM Flight f " +
            "LEFT JOIN FETCH f.airline a " +
            "LEFT JOIN FETCH f.originaAirport o " +
            "LEFT JOIN FETCH f.destinationAirport d " +
            "LEFT JOIN FETCH f.tags t " +
            "WHERE (:origin IS NULL OR o.code = :origin) " +
            "AND (:destination IS NULL OR d.code = :destination) " +
            "AND f.departureTime BETWEEN :from AND :to")

    List<Flight> findByOptionalOriginAndDestinationAndDepartureTime(
            @Param("origin") String origin,
            @Param("destination") String destination,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );

    //- devuelve los vuelos que poseen todas las tags indicadas (conjunción lógica). (SQL nativa
    //con GROUP BY … HAVING COUNT(DISTINCT))


    @Query(value = "SELECT f.* FROM flights f " +
            "JOIN flighttags ft ON f.id = ft.flight_id " +
            "JOIN tags t ON ft.tag_id = t.id " +
            "WHERE t.name IN :tags " +
            "GROUP BY f.id " +
            "HAVING COUNT(DISTINCT t.id) = :tamañoTags",
            nativeQuery = true)

   List<Flight> findFlightsWithTags(
           @Param("tags") Collection<String> tags,
            @Param("tamañoTags") int sizeTags);

}
