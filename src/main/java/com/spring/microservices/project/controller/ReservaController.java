package com.spring.microservices.project.controller;

import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.dto.response.ReservaResponse;
import com.spring.microservices.project.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para la gestión de reservas.
 * <p>
 * Expone endpoints para crear, consultar y eliminar reservas.
 * Utiliza {@link ReservaService} para la lógica de negocio.
 * </p>
 */
@RestController
@RequestMapping("/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService service;

    /**
     * Crea una nueva reserva.
     *
     * @param request objeto {@link ReservaRequest} que contiene los datos de la reserva a crear.
     *                Se valida automáticamente con las anotaciones de Jakarta Bean Validation.
     * @return {@link ResponseEntity} con la reserva creada y status HTTP 201 (CREATED).
     */
    @PostMapping
    public ResponseEntity<ReservaResponse> create(@Valid @RequestBody ReservaRequest request) {
        ReservaResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Obtiene la lista de todas las reservas.
     *
     * @return {@link ResponseEntity} con la lista de {@link ReservaResponse} y status HTTP 200 (OK).
     */
    @GetMapping
    public ResponseEntity<List<ReservaResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    /**
     * Obtiene una reserva por su ID.
     *
     * @param id identificador único de la reserva.
     * @return {@link ResponseEntity} con la reserva encontrada y status HTTP 200 (OK).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si la reserva no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * Elimina una reserva por su ID.
     *
     * @param id identificador único de la reserva a eliminar.
     * @return {@link ResponseEntity} sin contenido y status HTTP 204 (NO CONTENT).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si la reserva no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
