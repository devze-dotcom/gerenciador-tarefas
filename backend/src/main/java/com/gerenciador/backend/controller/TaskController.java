package com.gerenciador.backend.controller;




import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gerenciador.backend.dto.TaskRequestDTO;
import com.gerenciador.backend.dto.TaskResponseDTO;
import com.gerenciador.backend.dto.TaskStatusUpdateDTO;
import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;
import com.gerenciador.backend.model.TaskStatus;
import com.gerenciador.backend.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/task")
public class TaskController {

  
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }



    @PostMapping // C
    public ResponseEntity<TaskResponseDTO> criarTarefa(@Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.criarTarefa(dto));
    }

    @GetMapping("/{id}") // R
    public ResponseEntity<TaskResponseDTO> obterTarefa(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> obterTodasTarefas(
        @RequestParam(required = false) TaskStatus status,
        @RequestParam(required = false) Categoria categoria,
        @RequestParam(required = false) Prioridade prioridade
    ) {
        return ResponseEntity.ok(taskService.listarTarefas(status, categoria, prioridade));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> atualizarTarefa(
            @PathVariable Long id, @Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity.ok().body(taskService.atualizarTarefa(id, dto));
    }// U

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponseDTO> alterarStatus(
            @PathVariable Long id, 
            @Valid @RequestBody TaskStatusUpdateDTO dto) {
        return ResponseEntity.ok().body(taskService.alterarStatus(id, dto.status()));
    }// U

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        taskService.excluirTarefa(id);
        return ResponseEntity.noContent().build();
    } // D

    @DeleteMapping
    public ResponseEntity<?> deletarTodasTarefa() {
        taskService.excluirTodasTarefas();
        return ResponseEntity.noContent().build();
    } // DT

}
