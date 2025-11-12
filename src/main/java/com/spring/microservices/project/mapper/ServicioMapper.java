package com.spring.microservices.project.mapper;


import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.dto.response.ServicioResponse;
import com.spring.microservices.project.model.Servicio;

public class ServicioMapper {

    private ServicioMapper() { /* utilitario */ }

    public static Servicio toModel(ServicioRequest req) {
        if (req == null) return null;
        return Servicio.builder()
                .nombre(req.getNombre())
                .descripcion(req.getDescripcion())
                .precio(req.getPrecio())
                .build();
    }

    public static ServicioResponse toResponse(Servicio s) {
        if (s == null) return null;
        return ServicioResponse.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .descripcion(s.getDescripcion())
                .precio(s.getPrecio())
                .build();
    }
}
