package com.spring.microservices.project.repository.impl;

import com.spring.microservices.project.model.Servicio;
import com.spring.microservices.project.repository.ServicioRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación thread-safe simple en memoria.
 */
@Repository
public class InMemoryServicioRepository implements ServicioRepository {

    private final ConcurrentHashMap<Long, Servicio> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public Servicio save(Servicio servicio) {
        if (servicio.getId() == null) {
            servicio.setId(idGen.getAndIncrement());
        }
        store.put(servicio.getId(), servicio);
        return servicio;
    }

    @Override
    public Optional<Servicio> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Servicio> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return store.containsKey(id);
    }
}