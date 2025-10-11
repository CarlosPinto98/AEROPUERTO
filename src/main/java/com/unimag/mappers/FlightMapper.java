package com.unimag.mappers;


import com.unimag.DTO.FlightDTO;
import com.unimag.entidades.Airline;
import com.unimag.entidades.Airport;
import com.unimag.entidades.Flight;
import com.unimag.entidades.Passenger;
import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface FlightMapper {

    static FlightDTO toDTO(Flight flight);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "airline", ignore = true)
    @Mapping(target = "originAirport", ignore = true)
    @Mapping(target = "destinationAirport", ignore = true)
    @Mapping(target = "seatInventories", ignore = true)
    @Mapping(target = "bookingItems", ignore = true)
    @Mapping(target = "tags", ignore = true)
    Flight toEntity(FlightDTO.flightCreateRequest request);

    @Mapping(target = "flightId", source = "id")
    FlightDTO.flightResponse toDto(Flight entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "airline", ignore = true)
    @Mapping(target = "originAirport", ignore = true)
    @Mapping(target = "destinationAirport", ignore = true)
    @Mapping(target = "tags", ignore = true)
    @Mapping(target = "seatInventories", ignore = true)
    @Mapping(target = "bookingItems", ignore = true)
    void patch(FlightDTO.flightUpdateRequest updateRequest, @MappingTarget Flight flight);

    void updateEntityFromDTO(FlightDTO flightDTO, @MappingTarget Flight flight);


    //@Mapping(target = "flightId", source = "id")
    //FlightDTO.flightAirportView toAirportView(Flight entity); //Lo usa mapstruc automaticamenre en airport

    //@Mapping(target = "flightId", source = "id")
    //FlightDTO.flightAirlineView toAirlineView(Flight entity); //Lo usa mapstruc automaticamenre en airline
}

