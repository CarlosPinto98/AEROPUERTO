package com.unimag.API;

import com.unimag.DTO.FlightDTO;
import com.unimag.exception.NotFoundException;
import com.unimag.service.FlightService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.testcontainers.shaded.com.fasterxml.jackson.core.JsonProcessingException;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FlightController.class)
class FlightControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    FlightService service;

    @Test
    void createFlight() throws JsonProcessingException {

        FlightDTO.flightCreateRequest requestDTO = new FlightDTO.flightCreateRequest("LAX-JFK", "Delta", "2025-12-01T10:00:00");
        FlightDTO.flightResponse responseDTO = new FlightDTO.flightResponse(1L, "LAX-JFK", "Delta", "2025-12-01T10:00:00");
        String expectedLocationHeader = API_BASE_URL + "/1";
        when(service.create(any(FlightDTO.flightCreateRequest.class)))
                .thenReturn(requestDTO);

        mvc.perform(post(API_BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON) // Tipo de contenido de la petición
                        .content(om.writeValueAsString(requestDTO))) // Cuerpo de la petición en formato JSON

                .andExpect(status().isCreated())
                .andExpect(header().string("Location", expectedLocationHeader))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.route").value("LAX-JFK"));
    }

    @Test
    void getFlight() throws Exception {

        when(service.get(5L)).thenThrow(new NotFoundException("flight with ID: 5L not found"));

        mvc.perform(get("/api/flights/5"))
                .andExpect(status().isNotFound())
                .andExpect((ResultMatcher) jsonPath("$.message").value("flight with ID: 5L not found"));
    }

    @Test
    void deleteFlight() throws Exception {

        mvc.perform(delete("/api/flights/5"))
                .andExpect(status().isNoContent());
        verify(service).delete(5L);
    }
}