package com.unimag.API;

import com.unimag.DTO.PassengerDTO;
import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.service.PassengerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;


import static org.hamcrest.Matchers.containsString;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(PassengerControllerTest.class)

class PassengerControllerTest {

    @Autowired
    MockMvc mvc;

//    @Autowired
//    ObjectMapper om;

    @MockitoBean
    PassengerService service;

    @Test
    void createPassenger() throws Exception {
        // Crear el perfil del pasajero
        PassengerProfileDTO.passengerProfileCreateRequest profileRequest =
                new PassengerProfileDTO.passengerProfileCreateRequest("3001234567", "+57");

        PassengerDTO.passengerCreateRequest request =
                new PassengerDTO.passengerCreateRequest("Juan Pérez", "juan@example.com", profileRequest);

        PassengerDTO.passengerResponse response =
                new PassengerDTO.passengerResponse(1L, "Juan Pérez", "juan@example.com",
                        new PassengerDTO.passengerProfileView("3001234567", "+57"));


        // Ejecutar la petición POST y verificar la respuesta
        mvc.perform(post("/api/passengers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/passengers/1")))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Juan Pérez"))
                .andExpect(jsonPath("$.email").value("juan@example.com"))
                .andExpect(jsonPath("$.passengerProfile.phone").value("3001234567"))
                .andExpect(jsonPath("$.passengerProfile.countryCode").value("+57"));

    }


}