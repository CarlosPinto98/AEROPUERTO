package com.unimag.API;

import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.service.PassengerProfileService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.endsWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(PassengerProfileController.class)
class PassengerProfileControllerTest {

    private final PassengerProfileDTO passengerProfileDTO;

    @Autowired
    MockMvc mvc;

    @Autowired
    ObjectMapper om;

    @MockitoBean
    PassengerProfileService service;

    @Test
    void create() throws Exception{
        var req = new PassengerProfileDTO.passengerProfileCreateRequest("304", "+57");
        var resp = new PassengerProfileDTO.passengerProfileResponse(1L, "304", "+57");

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/passengerProfiles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", endsWith("/api/passengerProfiles/1")))
                .andExpect(jsonPath("$.passengerProfileID").value(1L));

        verify(service).create(any());
    }

    @Test
    void get() throws Exception{
        when(service.get(1L)).thenReturn(new PassengerProfileDTO.passengerProfileResponse(1L, "304", "+57"));

        mvc.perform(get("/api/passengerProfiles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.passengerProfileID").value(1L));
    }

    @Test
    void delete() throws Exception{

        mvc.perform(delete("/api/passengerProfiles/1"))
                .andExpect(status().isNoContent());
        verify(service).delete(1L);

    }

}