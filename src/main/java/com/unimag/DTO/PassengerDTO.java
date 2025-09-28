package com.unimag.DTO;

import java.io.Serializable;

public class PassengerDTO {

<<<<<<< HEAD
    public record passengerCreateRequest(String fullName, String email) implements Serializable {}
    public record passengerUpdateRequest(long id, String fullName, String email) implements Serializable {}
    public record passengerResponse(String fullName, String email) implements Serializable {}
=======
    public record passengerCreateRequest(String fullName, String email, passengerProfileDto passengerProfile) implements Serializable {}
    public record passengerProfileDto(String phone, String countryCode) implements Serializable {}
    public record passengerUpdateRequest(String fullName, String email, passengerProfileDto passengerProfile) implements Serializable {}
    public record passengerResponseBasic(String fullName, String email) implements Serializable {}
    public record passengerResponse(String fullName, String email, passengerProfileDto passengerProfile) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
}
