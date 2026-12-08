package com.gerenciador.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gerenciador.backend.dto.TaskRequestDTO;
import com.gerenciador.backend.dto.TaskResponseDTO;
import com.gerenciador.backend.exception.TarefaNaoEncontradaException;
import com.gerenciador.backend.model.Task;
import com.gerenciador.backend.model.TaskStatus;
import com.gerenciador.backend.repository.TaskRepository;

@Service
public class TaskService {

        @Autowired
        private TaskRepository taskRepository;

    public TaskResponseDTO buscarPorId(Long id){

        Task task = taskRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));

        return new TaskResponseDTO(
                task.getId(),
                task.getTarefa(),
                task.getTaskStatus(),
                task.getVencimento(),
                task.getDescricao(),
                task.getCategoria(),
                task.getPrioridade()
        );
    }

        public TaskResponseDTO criarTarefa(TaskRequestDTO dto) {
                Task task = new Task(
                                dto.tarefa(),
                                dto.vencimento(),
                                dto.descricao(),
                                dto.categoria(),
                                dto.prioridade());

                Task novTask = taskRepository.save(task);

                return new TaskResponseDTO(
                                novTask.getId(),
                                novTask.getTarefa(),
                                novTask.getTaskStatus(),
                                novTask.getVencimento(),
                                novTask.getDescricao(),
                                novTask.getCategoria(),
                                novTask.getPrioridade());
        }

        public List<TaskResponseDTO> listarTarefas() {
                return taskRepository.findAll()
                                .stream()
                                .map(task -> new TaskResponseDTO(
                                                task.getId(),
                                                task.getTarefa(),
                                                task.getTaskStatus(),
                                                task.getVencimento(),
                                                task.getDescricao(),
                                                task.getCategoria(),
                                                task.getPrioridade()))
                                .toList();
        }

        public TaskResponseDTO atualizarTarefa(Long id, TaskRequestDTO dto) {

                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada"));

                task.setTarefa(dto.tarefa());
                task.setVencimento(dto.vencimento());
                task.setDescricao(dto.descricao());
                task.setCategoria(dto.categoria());
                task.setPrioridade(dto.prioridade());

                Task taskAtualizada = taskRepository.save(task);

                return new TaskResponseDTO(
                                taskAtualizada.getId(),
                                taskAtualizada.getTarefa(),
                                taskAtualizada.getTaskStatus(),
                                taskAtualizada.getVencimento(),
                                taskAtualizada.getDescricao(),
                                taskAtualizada.getCategoria(),
                                taskAtualizada.getPrioridade());
        }

        public TaskResponseDTO alterarStatus(Long id, TaskStatus status) {

                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada"));

                task.setTaskStatus(status);
                Task taskAtualizada = taskRepository.save(task);

                return new TaskResponseDTO(
                                taskAtualizada.getId(),
                                taskAtualizada.getTarefa(),
                                taskAtualizada.getTaskStatus(),
                                taskAtualizada.getVencimento(),
                                taskAtualizada.getDescricao(),
                                taskAtualizada.getCategoria(),
                                taskAtualizada.getPrioridade());
        }

        public void excluirTarefa(Long id) {
                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada"));

                taskRepository.delete(task);

        }
}
