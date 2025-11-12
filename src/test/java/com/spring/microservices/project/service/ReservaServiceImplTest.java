package com.spring.microservices.project.service;

import com.spring.microservices.project.dto.request.ReservaRequest;
import com.spring.microservices.project.exception.EntityNotFoundException;
import com.spring.microservices.project.model.Reserva;
import com.spring.microservices.project.repository.ClienteRepository;
import com.spring.microservices.project.repository.ReservaRepository;
import com.spring.microservices.project.repository.ServicioRepository;
import com.spring.microservices.project.service.impl.ReservaServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaServiceImplTest {

    @Mock
    ReservaRepository reservaRepo;
    @Mock
    ClienteRepository clienteRepo;
    @Mock
    ServicioRepository servicioRepo;
    @InjectMocks
    ReservaServiceImpl service;

    @Test
    void create_shouldValidateClientAndService() {
        ReservaRequest req = ReservaRequest.builder()
                .idCliente(1L).idServicio(2L).fechaReserva(LocalDateTime.now().plusDays(1))
                .build();

        when(clienteRepo.existsById(1L)).thenReturn(true);
        when(servicioRepo.existsById(2L)).thenReturn(true);
        when(reservaRepo.save(any())).thenReturn(Reserva.builder().id(10L).idCliente(1L).idServicio(2L).build());

        var resp = service.create(req);

        assertThat(resp.getId()).isEqualTo(10L);
        verify(reservaRepo).save(any());
    }

    @Test
    void create_whenClientNotExists_shouldThrow() {
        ReservaRequest req = ReservaRequest.builder().idCliente(1L).idServicio(2L)
                .fechaReserva(LocalDateTime.now()).build();

        when(clienteRepo.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Cliente no encontrado");
    }

    @Test
    void findById_notFound_shouldThrow() {
        when(reservaRepo.findById(5L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findById(5L))
                .isInstanceOf(EntityNotFoundException.class);
    }
}
