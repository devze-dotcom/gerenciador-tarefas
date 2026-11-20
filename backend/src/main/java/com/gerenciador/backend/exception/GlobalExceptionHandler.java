package com.gerenciador.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    
    @ExceptionHandler(TarefaNaoEncontradaException.class)
    public ResponseEntity<String> tratarTarefaNaoEncontrada(
        TarefaNaoEncontradaException exception
    ) {
        return ResponseEntity
        .status(HttpStatus.NOT_FOUND)
        .body(exception.getMessage());
    }
}
