package com.unimag.API;

import com.unimag.DTO.AirlineDTO;
import com.unimag.exception.NotFoundException;
import com.unimag.service.AirlineService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(AirlineController.class)
class AirlineControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    ObjectMapper om;

    @MockitoBean
    AirlineService service;


    @Test
    void addAirline() throws Exception{

        var req = new AirlineDTO.airlineCreateRequest("JoseAirport", "12JL");
        var resp = new AirlineDTO.airlineResponse(12L, "JoseAirport", "12JL", null);

        when(service.create(any(AirlineDTO.airlineCreateRequest.class))).thenReturn(resp);

        mvc.perform(post("/api/airlines")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", Matchers.endsWith("/api/airlines/12")))
                .andExpect(jsonPath("$.id").value(12))
                .andExpect(jsonPath("$.name").value("JoseAirport"))
                .andExpect(jsonPath("$.code").value("12JL"));

    }

    @Test
    void getAirline() throws Exception {
        when(service.get(69L)).thenThrow(new NotFoundException("Member 99 not found"));

        mvc.perform(get("/api/airlines/69"))
                .andExpect(status().isNotFound())
                .andExpect((ResultMatcher) jsonPath("$.message").value("Member 99 not found"));
    }

    @Test
    void delete() throws Exception {

        mvc.perform(delete("/api/members/3"))
                .andExpect(status().isNoContent());
        verify(service).delete(3L);

    }
}