package com.spring.microservices.project.repository.impl;

import com.spring.microservices.project.model.Cliente;
import com.spring.microservices.project.repository.ClienteRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryClienteRepository implements ClienteRepository {
    private final ConcurrentHashMap<Long, Cliente> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public Cliente save(Cliente c) {
        if (c.getId() == null) c.setId(idGen.getAndIncrement());
        store.put(c.getId(), c);
        return c;
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Cliente> findAll() {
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