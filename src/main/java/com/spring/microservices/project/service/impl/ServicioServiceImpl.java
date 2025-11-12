package com.spring.microservices.project.service.impl;

import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.dto.response.ServicioResponse;
import com.spring.microservices.project.exception.EntityNotFoundException;
import com.spring.microservices.project.mapper.ServicioMapper;
import com.spring.microservices.project.model.Servicio;
import com.spring.microservices.project.repository.ServicioRepository;
import com.spring.microservices.project.service.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository repository;

    @Override
    public ServicioResponse create(ServicioRequest request) {
        Servicio toSave = ServicioMapper.toModel(request);
        Servicio saved = repository.save(toSave);
        return ServicioMapper.toResponse(saved);
    }

    @Override
    public List<ServicioResponse> findAll() {
        return repository.findAll().stream()
                .map(ServicioMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ServicioResponse findById(Long id) {
        return repository.findById(id)
                .map(ServicioMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Servicio no encontrado: " + id));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Servicio no encontrado: " + id);
        }
        repository.deleteById(id);
    }
}
