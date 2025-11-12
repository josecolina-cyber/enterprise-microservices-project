package com.spring.microservices.project.service;

import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.dto.response.ReservaResponse;

import java.util.List;

public interface ReservaService {
    ReservaResponse create(ReservaRequest request);
    List<ReservaResponse> findAll();
    ReservaResponse findById(Long id);
    void deleteById(Long id);
}
