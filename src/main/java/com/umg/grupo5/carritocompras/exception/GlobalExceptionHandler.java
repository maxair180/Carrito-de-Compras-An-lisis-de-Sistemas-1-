package com.umg.grupo5.carritocompras.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        // Aquí capturamos el mensaje que pusiste en el "throw new RuntimeException"
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST) // Cambiamos el 500 por un 400 (Bad Request)
                .body(ex.getMessage());
    }
}