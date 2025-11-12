package com.spring.microservices.project.mapper;

import com.spring.microservices.project.dto.request.ClienteRequest;
import com.spring.microservices.project.dto.response.ClienteResponse;
import com.spring.microservices.project.model.Cliente;

public class ClienteMapper {
    public static Cliente toModel(ClienteRequest r) {
        return Cliente.builder()
                .nombre(r.getNombre())
                .email(r.getEmail())
                .telefono(r.getTelefono())
                .build();
    }

    public static ClienteResponse toResponse(Cliente c) {
        return ClienteResponse.builder()
                .id(c.getId())
                .nombre(c.getNombre())
                .email(c.getEmail())
                .telefono(c.getTelefono())
                .build();
    }
}
