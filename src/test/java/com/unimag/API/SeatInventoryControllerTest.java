package com.unimag.API;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.entidades.Cabin;
import com.unimag.exception.NotFoundException;
import com.unimag.service.SeatIventoryService;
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



@WebMvcTest(SeatInventoryController.class)
class SeatInventoryControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    SeatIventoryService service;

    @Test
    void creSeatInventoryResponseResponseEntity() throws JsonProcessingException {

        var req = new SeatInventoryDTO.seatInventoryCreateRequest(2, 1, Cabin.ECONOMY);
        var resp = new SeatInventoryDTO.seatInventoryResponse(2L,2, 1, Cabin.ECONOMY, "holita");

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/seatInventories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.endsWith("/api/seatInventories/2")))
                .andExpect(jsonPath("$.seatInventoryId").value(2L));
    }

    @Test
    void getSeatInventoryResponse() throws Exception {

        when(service.get(5L)).thenThrow(new NotFoundException("SeatInventory with ID: 5L not found"));

        mvc.perform(get("/api/seatInventories/5"))
                .andExpect(status().isNotFound())
                .andExpect((ResultMatcher) jsonPath("$.message").value("SeatInventory with ID: 5L not found"));
    }

    @Test
    void deleteSeatInventoryResponse() throws Exception {

        mvc.perform(delete("/api/seatInventories/5"))
                .andExpect(status().isNoContent());
        verify(service).delete(5L);
    }
}