package com.spring.microservices.project.controller;


import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.dto.response.ServicioResponse;
import com.spring.microservices.project.service.ServicioService;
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
 * Controlador REST para la gestión de servicios.
 * <p>
 * Expone endpoints para crear, consultar y eliminar servicios.
 * Utiliza {@link ServicioService} para la lógica de negocio.
 * </p>
 */
@RestController
@RequestMapping("/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService service;

    /**
     * Crea un nuevo servicio.
     *
     * @param request objeto {@link ServicioRequest} que contiene los datos del servicio a crear.
     *                Se valida automáticamente con las anotaciones de Jakarta Bean Validation.
     * @return {@link ResponseEntity} con el servicio creado y status HTTP 201 (CREATED).
     */
    @PostMapping
    public ResponseEntity<ServicioResponse> create(@Valid @RequestBody ServicioRequest request) {
        ServicioResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Obtiene la lista de todos los servicios.
     *
     * @return {@link ResponseEntity} con la lista de {@link ServicioResponse} y status HTTP 200 (OK).
     */
    @GetMapping
    public ResponseEntity<List<ServicioResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    /**
     * Obtiene un servicio por su ID.
     *
     * @param id identificador único del servicio.
     * @return {@link ResponseEntity} con el servicio encontrado y status HTTP 200 (OK).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si el servicio no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ServicioResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * Elimina un servicio por su ID.
     *
     * @param id identificador único del servicio a eliminar.
     * @return {@link ResponseEntity} sin contenido y status HTTP 204 (NO CONTENT).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si el servicio no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
