package com.spring.microservices.project.service;


import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.dto.response.ServicioResponse;

import java.util.List;

public interface ServicioService {
    ServicioResponse create(ServicioRequest request);
    List<ServicioResponse> findAll();
    ServicioResponse findById(Long id);
    void deleteById(Long id);
}
