package com.unimag.API;

import com.unimag.DTO.AirportDTO;
import com.unimag.service.AirportService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.core.JsonProcessingException;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AirportController.class)

class AirportControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    AirportService service;

    @Test
    void createAirline() throws JsonProcessingException {

        var req = new AirportDTO.AirportCreateRequest("AirportJose","13B","Santa Marta");
        var resp = new AirportDTO.AirportResponse(13L,"AirportJose","13B","Santa Marta", null , null);

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/airports")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(header().string("Location", Matchers.endsWith("/api/airlines/13")))
                .andExpect(jsonPath("$.id").value(13));

    }

    @Test
    void getAirline() {
    }

    @Test
    void delete() {
        mvc.perform(delete("/api/airports/3"))
                .andExpect(status().isNoContent());
        verify(service).delete(3L);
    }
}