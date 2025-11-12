package com.spring.microservices.project.service.impl;


import com.spring.microservices.project.dto.request.ClienteRequest;
import com.spring.microservices.project.dto.response.ClienteResponse;
import com.spring.microservices.project.exception.EntityNotFoundException;
import com.spring.microservices.project.mapper.ClienteMapper;
import com.spring.microservices.project.model.Cliente;
import com.spring.microservices.project.repository.ClienteRepository;
import com.spring.microservices.project.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;

    @Override
    public ClienteResponse create(ClienteRequest request) {
        Cliente c = ClienteMapper.toModel(request);
        return ClienteMapper.toResponse(repository.save(c));
    }

    @Override
    public List<ClienteResponse> findAll() {
        return repository.findAll().stream().map(ClienteMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public ClienteResponse findById(Long id) {
        return repository.findById(id)
                .map(ClienteMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado: " + id));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id))
            throw new EntityNotFoundException("Cliente no encontrado: " + id);
        repository.deleteById(id);
    }
}
