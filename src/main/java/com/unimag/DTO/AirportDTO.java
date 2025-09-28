package com.unimag.DTO;

import java.io.Serializable;

public class AirportDTO {

    public record AirportCreateRequest(String name, String code, String city) implements Serializable {}
<<<<<<< HEAD
    public record AirportUpdateRequest(Long id,String name, String code, String city) implements Serializable {}
=======
    public record AirportUpdateRequest(String name, String code, String city) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
    public record AirportResponse(Long id, String name, String code, String city) implements Serializable {}
}
