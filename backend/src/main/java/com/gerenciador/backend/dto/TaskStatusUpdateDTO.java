package com.gerenciador.backend.dto;

import com.gerenciador.backend.model.TaskStatus;

import jakarta.validation.constraints.NotNull;

public record TaskStatusUpdateDTO(
    @NotNull(message = "O status é obrigatório")
    TaskStatus status

    ) 
    
{}
