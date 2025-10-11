package com.unimag.API;

import com.unimag.DTO.BookingDTO;
import com.unimag.exception.NotFoundException;
import com.unimag.service.BookingService;
import org.hamcrest.Matchers;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookingController.class)

class BookingControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    BookingService service;

    @Test
    void createBooking() throws JsonProcessingException {

        var req = new BookingDTO.bookingCreateRequest(12L, null);
        var resp = new BookingDTO.bookingResponse(13L, null, null,null );

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(header().string("Location", Matchers.endsWith("/api/airlines/13")))
                .andExpect(jsonPath("$.id").value(13));
    }

    @Test
    void getBookings() throws Exception {

        when(service.get(69L)).thenThrow(new NotFoundException("Booking 99 not found"));

        mvc.perform(get("/api/bookings/69"))
                .andExpect(status().isNotFound())
                .andExpect((ResultMatcher) jsonPath("$.message").value("booking 99 not found"));
    }

    @Test
    void delete() {

        mvc.perform(delete("/api/bookings/3"))
                .andExpect(status().isNoContent());
        verify(service).delete(3L);
    }
}