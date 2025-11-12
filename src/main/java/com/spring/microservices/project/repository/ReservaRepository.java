package com.spring.microservices.project.repository;


import com.spring.microservices.project.model.Reserva;

import java.util.List;
import java.util.Optional;

public interface ReservaRepository {
    Reserva save(Reserva reserva);
    Optional<Reserva> findById(Long id);
    List<Reserva> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}