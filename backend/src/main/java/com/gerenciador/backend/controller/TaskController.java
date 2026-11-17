package com.gerenciador.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerenciador.backend.dto.TaskResponseDTO;
import com.gerenciador.backend.service.TaskService;

@RestController 
@RequestMapping("/task")
public class TaskController {
    
    @Autowired 
    private TaskService taskService;


    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> obterTarefa(@PathVariable Long id){
        return ResponseEntity.ok(taskService.)
    }
}
