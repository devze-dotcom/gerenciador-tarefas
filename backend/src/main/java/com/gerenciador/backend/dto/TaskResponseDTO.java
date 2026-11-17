package com.gerenciador.backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;
import com.gerenciador.backend.model.TaskStatus;

public record TaskResponseDTO(

        Long id,
        String tarefa,
        TaskStatus taskStatus,
        LocalDate vencimento,
        String descricao,
        Categoria categoria,
        Prioridade prioridade
    
    ) {
}
