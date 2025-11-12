package com.spring.microservices.project.controller;

import com.spring.microservices.project.dto.request.ClienteRequest;
import com.spring.microservices.project.dto.response.ClienteResponse;
import com.spring.microservices.project.service.ClienteService;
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
 * Controlador REST para la gestión de clientes.
 * <p>
 * Expone endpoints para crear, consultar y eliminar clientes.
 * Utiliza {@link ClienteService} para la lógica de negocio.
 * </p>
 */
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    /**
     * Crea un nuevo cliente.
     *
     * @param req objeto {@link ClienteRequest} que contiene los datos del cliente a crear.
     *            Se valida automáticamente con las anotaciones de validación de Jakarta Bean Validation.
     * @return {@link ResponseEntity} con el cliente creado y status HTTP 201 (CREATED).
     */
    @PostMapping
    public ResponseEntity<ClienteResponse> create(@Valid @RequestBody ClienteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    /**
     * Obtiene la lista de todos los clientes.
     *
     * @return {@link ResponseEntity} con la lista de {@link ClienteResponse} y status HTTP 200 (OK).
     */
    @GetMapping
    public ResponseEntity<List<ClienteResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    /**
     * Obtiene un cliente por su ID.
     *
     * @param id identificador único del cliente.
     * @return {@link ResponseEntity} con el cliente encontrado y status HTTP 200 (OK).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si el cliente no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * Elimina un cliente por su ID.
     *
     * @param id identificador único del cliente a eliminar.
     * @return {@link ResponseEntity} sin contenido y status HTTP 204 (NO CONTENT).
     * @throws com.spring.microservices.project.exception.EntityNotFoundException si el cliente no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
