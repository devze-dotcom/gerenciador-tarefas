package com.gerenciador.backend.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String tarefa;

    @Enumerated(EnumType.STRING)
    @Column
    private TaskStatus taskStatus;

    @Column
    private LocalDate vencimento;

    @Column(length = 500)
    
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column
    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    @Column
    private Prioridade prioridade;

    protected Task() {
    }

    public Task(
            String tarefa,
            LocalDate vencimento,
            String descricao,
            Categoria categoria,
            Prioridade prioridade) {
        this.tarefa = tarefa;
        this.vencimento = vencimento;
        this.descricao = descricao;
        this.categoria = categoria;
        this.prioridade = prioridade;
        this.taskStatus = TaskStatus.PENDENTE;
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTarefa() {
        return tarefa;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }

    public void setVencimento(LocalDate vencimento) {
        this.vencimento = vencimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }
}