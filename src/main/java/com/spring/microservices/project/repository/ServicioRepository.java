package com.spring.microservices.project.repository;


import com.spring.microservices.project.model.Servicio;

import java.util.List;
import java.util.Optional;

public interface ServicioRepository {
    Servicio save(Servicio servicio);
    Optional<Servicio> findById(Long id);
    List<Servicio> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}