package com.spring.microservices.project.service.impl;

import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.dto.response.ReservaResponse;
import com.spring.microservices.project.exception.EntityNotFoundException;
import com.spring.microservices.project.mapper.ReservaMapper;
import com.spring.microservices.project.model.Reserva;
import com.spring.microservices.project.repository.ClienteRepository;
import com.spring.microservices.project.repository.ReservaRepository;
import com.spring.microservices.project.repository.ServicioRepository;
import com.spring.microservices.project.service.ReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de reservas: valida existencia de cliente y servicio antes de crear.
 */
@Service
@RequiredArgsConstructor
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository repository;
    private final ClienteRepository clienteRepo;
    private final ServicioRepository servicioRepo;

    @Override
    public ReservaResponse create(ReservaRequest req) {
        if (!clienteRepo.existsById(req.getIdCliente()))
            throw new EntityNotFoundException("Cliente no encontrado: " + req.getIdCliente());
        if (!servicioRepo.existsById(req.getIdServicio()))
            throw new EntityNotFoundException("Servicio no encontrado: " + req.getIdServicio());

        Reserva saved = repository.save(ReservaMapper.toModel(req));
        return ReservaMapper.toResponse(saved);
    }

    @Override
    public List<ReservaResponse> findAll() {
        return repository.findAll().stream()
                .map(ReservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReservaResponse findById(Long id) {
        return repository.findById(id)
                .map(ReservaMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada: " + id));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id))
            throw new EntityNotFoundException("Reserva no encontrada: " + id);
        repository.deleteById(id);
    }
}
