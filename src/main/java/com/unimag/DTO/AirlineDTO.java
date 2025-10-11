package com.unimag.DTO;

import java.io.Serializable;

public class AirlineDTO {
    public record airlineCreateRequest(String name, String code) implements Serializable{}
    public record airlineUpdateRequest(String name, String code) implements Serializable {}
    public record airlineResponse(long id, String name, String code, Object o) implements Serializable{}

    public record airlineFlightView(Long id, String name, String code) implements Serializable{}
}
