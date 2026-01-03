package com.example.transaccion.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

public class transaccion {

    @Id
    private Long id;
    private LocalDateTime fecha;
    private Double monto;
    private Double comision;

    public transaccion() {}

    public transaccion(Long id, Double monto, Double comision, LocalDateTime fecha) {
        this.id = id;
        this.monto = monto;
        this.comision = comision;
        this.fecha = fecha;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Double getMonto() {
        return monto;
    }
    public void setMonto(Double monto) {
        this.monto = monto;
    }
    public Double getComision() {
        return comision;
    }
    public void setComision(Double comision) {
        this.comision = comision;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
