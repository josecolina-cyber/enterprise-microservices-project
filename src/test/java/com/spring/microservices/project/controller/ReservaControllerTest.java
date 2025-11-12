package com.spring.microservices.project.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.dto.response.ReservaResponse;
import com.spring.microservices.project.service.ReservaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReservaController.class)
class ReservaControllerTest {

    @Autowired MockMvc mvc;
    @Autowired
    ObjectMapper mapper;

    @MockBean
    ReservaService service;

    @Test
    void postCreate_shouldReturn201() throws Exception {
        ReservaRequest req = ReservaRequest.builder()
                .idCliente(1L).idServicio(2L)
                .fechaReserva(LocalDateTime.now().plusDays(1))
                .build();

        ReservaResponse resp = ReservaResponse.builder()
                .id(1L).idCliente(1L).idServicio(2L)
                .fechaReserva(req.getFechaReserva())
                .build();

        when(service.create(any(ReservaRequest.class))).thenReturn(resp);

        mvc.perform(post("/reservas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.idCliente").value(1))
                .andExpect(jsonPath("$.idServicio").value(2));
    }
}