package com.example.transaccion.service;

import com.example.transaccion.repository.TransaccionRepository;
import com.example.transaccion.exception.BusinessException;
import com.example.transaccion.model.transaccion;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Mono;

@Service
public class TransaccionService {

    private final TransaccionRepository repository;

    public TransaccionService(TransaccionRepository repository) {
        this.repository = repository;
    }

    public Mono<transaccion> crearTransaccion(transaccion transaccion) {

        return Mono.justOrEmpty(transaccion.getMonto())
            .filter(monto -> monto > 0)
            .switchIfEmpty(
                Mono.error(new BusinessException("el monto debe ser mayor a cero"))
            )
            .map(monto -> {
                double comision = caulcularComision(monto);

                return new transaccion(
                    transaccion.getId(),
                    monto,
                    comision,
                    LocalDateTime.now()
                );
            })
            .flatMap(repository::save);
    }

    public double caulcularComision(Double monto) {
        return monto > 10000 ? monto * 0.05 : monto * 0.02;
    }
}
