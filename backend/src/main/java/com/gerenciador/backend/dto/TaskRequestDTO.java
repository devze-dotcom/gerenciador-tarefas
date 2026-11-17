package com.gerenciador.backend.dto;

import java.time.LocalDate;

import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskRequestDTO (
    
    @NotBlank(message = "A tarefa é obrigatória")
    @Size(max = 150, message = "A tarefa deve ter no máximo 150 caracteres")
    String tarefa,

    @Size(max = 500, message = "A descrição deve ter no máximo 500 caractéres")
    String descricao,

    @NotNull (message = "A categoria é obrigatória")
    Categoria categoria,

    @NotNull (message = "O vencimento é obrigatório")
    LocalDate vencimento,

    @NotNull (message = "A prioridade é obrigatória")
    Prioridade prioridade


) {}
