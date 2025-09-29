package com.unimag.DTO;

import java.io.Serializable;
import java.util.List;

public class AirlineDTO {
    public record airlineCreateRequest(String name, String code) implements Serializable{}
    public record airlineUpdateRequest(Long airlineId,String name, String code) implements Serializable {}
    public record airlineDtoResponse(long id, String name, String code, List<Long> flights) implements Serializable{}

}
