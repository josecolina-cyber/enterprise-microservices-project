package com.spring.microservices.project.repository.impl;

import com.spring.microservices.project.model.Reserva;
import com.spring.microservices.project.repository.ReservaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación thread-safe simple en memoria
 */
@Repository
public class InMemoryReservaRepository implements ReservaRepository {

    private final ConcurrentHashMap<Long, Reserva> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public Reserva save(Reserva reserva) {
        if (reserva.getId() == null) {
            reserva.setId(idGen.getAndIncrement());
        }
        store.put(reserva.getId(), reserva);
        return reserva;
    }

    @Override
    public Optional<Reserva> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Reserva> findAll() {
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
