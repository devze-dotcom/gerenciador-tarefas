package com.gerenciador.backend.exception;

public class TarefaNaoEncontradaException extends RuntimeException {
    public TarefaNaoEncontradaException(String mensagem){
        super(mensagem);
    }
}
