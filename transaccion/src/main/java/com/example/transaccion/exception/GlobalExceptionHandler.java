package com.example.transaccion.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public Mono<ErrorResponse> handleBusinessException(BusinessException ex) {
        return Mono.just(
            new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(Exception.class)
    public Mono<ErrorResponse> handleGenericException(Exception ex) {
        return Mono.just(
            new ErrorResponse("Error interno del servidor", HttpStatus.INTERNAL_SERVER_ERROR.value())
        );
    }
}
