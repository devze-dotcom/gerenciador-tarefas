package com.gerenciador.backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String tarefa;

    @Column
    private TaskStatus taskStatus;

    @Column
    private LocalDateTime vencimento;

    @Column
    private String descricao;

    @Column
    private Categoria categoria;

    @Column
    private Prioridade prioridade;

}
