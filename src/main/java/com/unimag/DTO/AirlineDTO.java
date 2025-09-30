package com.unimag.DTO;

import java.io.Serializable;

public class AirlineDTO {
    public record airlineCreateRequest(String name, String code) implements Serializable{}
    public record airlineUpdateRequest(String name, String code) implements Serializable {}
    public record airlineDtoResponse(long id, String name, String code) implements Serializable{}

}
