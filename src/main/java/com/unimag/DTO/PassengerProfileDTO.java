package com.unimag.DTO;

import java.io.Serializable;

public class PassengerProfileDTO {

    public Object PassengerProfile() {
    }

    public record passengerProfileCreateRequest(String phoneNumber, String countryCode) implements Serializable {}
    public record passengerProfileUpdateRequest(Long passengerProfileID,String phoneNumber, String countryCode, Long passengerId) implements Serializable {}
    public record passengerProfileResponse(Long passengerProfileID, String phoneNumber, String countryCode) implements Serializable {}
}
