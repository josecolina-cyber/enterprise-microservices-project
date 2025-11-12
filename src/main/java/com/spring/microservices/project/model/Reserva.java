package com.spring.microservices.project.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad del dominio Reserva
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    private Long id;
    private Long idCliente;
    private Long idServicio;
    private LocalDateTime fechaReserva;
}