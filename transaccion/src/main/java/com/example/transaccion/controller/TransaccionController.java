package com.example.transaccion.controller;

import com.example.transaccion.model.transaccion;
import com.example.transaccion.service.TransaccionService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {

    private final TransaccionService service;

    public TransaccionController(TransaccionService service) {
        this.service = service;
    }
    @PostMapping
    public Mono<transaccion> crearTransaccion(@RequestBody transaccion transaccion) {
        return service.crearTransaccion(transaccion);
    }

}
