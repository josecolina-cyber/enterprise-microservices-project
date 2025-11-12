package com.spring.microservices.project.mapper;

import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.dto.response.ReservaResponse;
import com.spring.microservices.project.model.Reserva;

public class ReservaMapper {

    private ReservaMapper() { /* utilitario */ }

    public static Reserva toModel(ReservaRequest req) {
        if (req == null) return null;
        return Reserva.builder()
                .idCliente(req.getIdCliente())
                .idServicio(req.getIdServicio())
                .fechaReserva(req.getFechaReserva())
                .build();
    }

    public static ReservaResponse toResponse(Reserva r) {
        if (r == null) return null;
        return ReservaResponse.builder()
                .id(r.getId())
                .idCliente(r.getIdCliente())
                .idServicio(r.getIdServicio())
                .fechaReserva(r.getFechaReserva())
                .build();
    }
}
