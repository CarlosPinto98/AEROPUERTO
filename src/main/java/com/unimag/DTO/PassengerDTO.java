package com.unimag.DTO;

import java.io.Serializable;

public class PassengerDTO {


    public record passengerCreateRequest(String fullName, String email) implements Serializable { }
    public record passengerProfileDto(String phone, String countryCode) implements Serializable { }
    public record passengerUpdateRequest(String fullName, String email, PassengerProfileDTO profile) implements Serializable { }
    public record passengerResponse(Long id ,String fullName, String email, PassengerProfileDTO profile) implements Serializable { }
}
