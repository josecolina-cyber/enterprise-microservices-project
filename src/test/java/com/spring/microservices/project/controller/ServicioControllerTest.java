package com.spring.microservices.project.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.dto.response.ServicioResponse;
import com.spring.microservices.project.service.ServicioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(ServicioController.class)
class ServicioControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @MockBean
    private ServicioService service;

    @Test
    void postCreate_shouldReturn201() throws Exception {
        ServicioRequest req = ServicioRequest.builder()
                .nombre("Peinado")
                .descripcion("Peinado formal")
                .precio(30000.0)
                .build();

        ServicioResponse resp = ServicioResponse.builder()
                .id(1L).nombre("Peinado").descripcion("Peinado formal").precio(30000.0).build();

        when(service.create(any(ServicioRequest.class))).thenReturn(resp);

        mvc.perform(post("/servicios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Peinado"));
    }
}