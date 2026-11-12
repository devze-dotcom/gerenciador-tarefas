package com.gerenciador.backend.model;

public enum TaskStatus {
    PENDENTE(0),
    EM_ANDAMENTO(1),
    CONCLUIDO(2);

    private final Integer codigo;

    TaskStatus(Integer codigo){
        this.codigo = codigo;
    }

    public Integer getCodigo(){
        return this.codigo;
    }

}
