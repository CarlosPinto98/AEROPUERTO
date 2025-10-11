package com.unimag.API;

import com.unimag.DTO.BookingItemDTO;
import com.unimag.entidades.Cabin;
import com.unimag.service.BookingItemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.core.JsonProcessingException;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(BookItemsController.class)
class BookItemsControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    BookingItemService service;

    @Test
    void create() throws JsonProcessingException {

        var req = new BookingItemDTO.bookingItemCreateRequest(new BigDecimal(13),2, Cabin.ECONOMY, 12L, 14L);
        var resp = new BookingItemDTO.bookingItemReponse(13L, Cabin.ECONOMY, 12L, null);

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/bookingItems")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.endsWith("/api/bookingItems/13")))
                .andExpect(jsonPath("$.bookingitemsId").value(13));
    }

    @Test
    void getByFlight() {

        when(service.get(13L)).thenReturn( new BookingItemDTO.bookingItemReponse(13L, Cabin.ECONOMY, 12L, null));
        mvc.perform(get("/api/bookingItems/13")).andExpect(status().isOk())
                .andExpect(jsonPath("$.bookingitemsId").value(13L));
    }

    @Test
    void delete() {
    }
}