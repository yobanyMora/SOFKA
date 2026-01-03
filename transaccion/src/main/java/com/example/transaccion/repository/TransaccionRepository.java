package com.example.transaccion.repository;

import com.example.transaccion.model.transaccion;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionRepository
        extends ReactiveCrudRepository<transaccion, Long> {
}
