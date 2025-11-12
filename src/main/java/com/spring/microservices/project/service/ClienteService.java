package com.spring.microservices.project.service;

import com.spring.microservices.project.dto.request.ClienteRequest;
import com.spring.microservices.project.dto.response.ClienteResponse;

import java.util.List;

public interface ClienteService {
    ClienteResponse create(ClienteRequest request);
    List<ClienteResponse> findAll();
    ClienteResponse findById(Long id);
    void deleteById(Long id);
}