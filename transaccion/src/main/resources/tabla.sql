CREATE TABLE IF NOT EXISTS transaccion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    monto DOUBLE,
    comision DOUBLE,
    fecha TIMESTAMP
);