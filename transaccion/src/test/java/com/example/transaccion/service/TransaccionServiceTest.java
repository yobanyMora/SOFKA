package com.example.transaccion.service;

import com.example.transaccion.exception.BusinessException;
import com.example.transaccion.model.transaccion;
import com.example.transaccion.repository.TransaccionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class TransaccionServiceTest {

    @Mock
    private TransaccionRepository repository;

    @InjectMocks
    private TransaccionService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void crearTransaccion_calculaComision() {
        transaccion entrada = new transaccion();
        entrada.setMonto(10000.0);

        transaccion salidaMock = new transaccion(
                1L,
                10000.0,
                500.0,
                LocalDateTime.now()
        );

        when(repository.save(any(transaccion.class)))
                .thenReturn(Mono.just(salidaMock));

        Mono<transaccion> resultado = service.crearTransaccion(entrada);
        StepVerifier.create(resultado)
                .expectNextMatches(tx ->
                        tx.getComision() == 500.0 &&
                        tx.getMonto() == 10000.0
                )
                .verifyComplete();
    }

    @Test
        void crearTransaccion_montoInvalido() {

        transaccion tx = new transaccion(null, 0.0, null, null);

        StepVerifier.create(service.crearTransaccion(tx))
                .expectError(BusinessException.class)
                .verify();
        }
}
