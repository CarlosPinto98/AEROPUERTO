package com.unimag.API;

import com.unimag.DTO.TagDTO;
import com.unimag.exception.NotFoundException;
import com.unimag.service.TagService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.test.web.servlet.ResultMatcher;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(TagController.class)
class TagControllerTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper om;
    @MockitoBean
    TagService service;

    @Test
    void createTag() throws Exception {

        var req = new TagDTO.tagCreateRequest("Name");
        var resp = new TagDTO.tagResponse(2L,"Name");

        when(service.create(any())).thenReturn(resp);

        mvc.perform(post("/api/tags")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req))).andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.endsWith("/api/tags/2")))
                .andExpect(jsonPath("$.tagId").value(2L));
    }

    @Test
    void getTag() throws Exception {

        when(service.get(5L)).thenReturn(new TagDTO.tagResponse(5L,"Name"));
        mvc.perform(get("/api/tags/5")).andExpect(status().isOk())
                .andExpect((ResultMatcher) jsonPath("$.tagId").value(5L));
    }

    @Test
    void get() throws Exception{

        when(service.get(5L)).thenThrow(new NotFoundException("Tag with 5L"));

        mvc.perform(get("/api/tags/5"))
                .andExpect(status().isNotFound())
                .andExpect((ResultMatcher) jsonPath("$.message").value("Tag with 5L"));

        return null;
    }

    @Test
    void delete() throws Exception {

        mvc.perform(delete("/api/tags/5"))
                .andExpect(status().isNoContent());
        verify(service).delete(5L);

    }
}