package com.spring.microservices.project.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Manejador global de excepciones para la aplicación.
 * <p>
 * Intercepta excepciones lanzadas por los controladores y construye
 * respuestas HTTP consistentes con información detallada del error.
 * </p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones del tipo {@link EntityNotFoundException}.
     *
     * @param ex  la excepción lanzada cuando una entidad no es encontrada.
     * @param req la solicitud HTTP que generó la excepción.
     * @return {@link ResponseEntity} con un cuerpo de error y status HTTP 404 (NOT FOUND).
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleNotFound(EntityNotFoundException ex, HttpServletRequest req) {
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage(), req.getRequestURI());
    }

    /**
     * Maneja excepciones de validación de argumentos de métodos,
     * típicamente lanzadas por {@link jakarta.validation.Valid}.
     *
     * @param ex  la excepción {@link MethodArgumentNotValidException} que contiene los errores de validación.
     * @param req la solicitud HTTP que generó la excepción.
     * @return {@link ResponseEntity} con un cuerpo de error detallando los campos inválidos y status HTTP 400 (BAD REQUEST).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return buildError(HttpStatus.BAD_REQUEST, "Validación fallida: " + details, req.getRequestURI());
    }

    /**
     * Maneja cualquier excepción genérica no capturada por otros manejadores.
     *
     * @param ex  la excepción genérica lanzada.
     * @param req la solicitud HTTP que generó la excepción.
     * @return {@link ResponseEntity} con un cuerpo de error y status HTTP 500 (INTERNAL SERVER ERROR).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneric(Exception ex, HttpServletRequest req) {
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno", req.getRequestURI());
    }

    /**
     * Construye la respuesta de error estándar para los manejadores de excepción.
     *
     * @param status  el estado HTTP correspondiente al error.
     * @param message el mensaje de error detallado.
     * @param path    la ruta de la solicitud que generó el error.
     * @return {@link ResponseEntity} con un mapa que contiene:
     * <ul>
     *     <li>timestamp: momento en que ocurrió el error</li>
     *     <li>status: código HTTP</li>
     *     <li>error: descripción del estado HTTP</li>
     *     <li>message: mensaje detallado del error</li>
     *     <li>path: ruta de la solicitud</li>
     * </ul>
     */
    private ResponseEntity<Map<String, Object>> buildError(HttpStatus status, String message, String path) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", Instant.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        body.put("path", path);
        return ResponseEntity.status(status).body(body);
    }
}
