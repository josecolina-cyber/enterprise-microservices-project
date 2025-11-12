package com.spring.microservices.project.service;


import com.spring.microservices.project.dto.request.ServicioRequest;
import com.spring.microservices.project.exception.EntityNotFoundException;
import com.spring.microservices.project.model.Servicio;
import com.spring.microservices.project.repository.ServicioRepository;
import com.spring.microservices.project.service.impl.ServicioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServicioServiceImplTest {

    @Mock
    private ServicioRepository repo;

    @InjectMocks
    private ServicioServiceImpl service;

    @Test
    void create_shouldSaveAndReturnResponse() {
        ServicioRequest req = ServicioRequest.builder()
                .nombre("Corte")
                .descripcion("Corte de cabello")
                .precio(20000.0)
                .build();

        Servicio saved = Servicio.builder().id(1L).nombre(req.getNombre())
                .descripcion(req.getDescripcion()).precio(req.getPrecio()).build();

        when(repo.save(any())).thenReturn(saved);

        var resp = service.create(req);

        assertThat(resp).isNotNull();
        assertThat(resp.getId()).isEqualTo(1L);
        assertThat(resp.getNombre()).isEqualTo("Corte");

        verify(repo, times(1)).save(any());
    }

    @Test
    void findById_whenNotFound_throwsEntityNotFound() {
        when(repo.findById(5L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findById(5L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Servicio no encontrado");
    }
}
