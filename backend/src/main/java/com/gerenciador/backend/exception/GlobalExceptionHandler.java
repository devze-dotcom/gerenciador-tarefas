package com.gerenciador.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TarefaNaoEncontradaException.class)
    public ProblemDetail tratarTarefaNaoEncontrada(
            TarefaNaoEncontradaException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage());

        problem.setTitle("Tarefa Não Encontrada!");
        return problem;
    }

    @ExceptionHandler(TarefaDuplicadaException.class)
    public ProblemDetail tratarTarefaDuplicada(TarefaDuplicadaException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                ex.getMessage());

        problem.setTitle("Tarefa Duplicada");
        return problem;
    }
}
