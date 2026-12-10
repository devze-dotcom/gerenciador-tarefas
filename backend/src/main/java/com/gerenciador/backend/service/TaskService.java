package com.gerenciador.backend.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gerenciador.backend.dto.TaskRequestDTO;
import com.gerenciador.backend.dto.TaskResponseDTO;
import com.gerenciador.backend.exception.TarefaDuplicadaException;
import com.gerenciador.backend.exception.TarefaNaoEncontradaException;
import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;
import com.gerenciador.backend.model.Task;
import com.gerenciador.backend.model.TaskStatus;
import com.gerenciador.backend.repository.TaskRepository;
import com.gerenciador.backend.repository.specification.TaskSpecification;

@Service
public class TaskService {

        private final TaskRepository taskRepository;

        public TaskService(TaskRepository taskRepository) {
                this.taskRepository = taskRepository;
        }

        @Transactional(readOnly = true)
        public TaskResponseDTO buscarPorId(Long id) {

                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada!"));

                return new TaskResponseDTO(
                                task.getId(),
                                task.getTarefa(),
                                task.getTaskStatus(),
                                task.getVencimento(),
                                task.getDescricao(),
                                task.getCategoria(),
                                task.getPrioridade());
        }

        @Transactional
        public TaskResponseDTO criarTarefa(TaskRequestDTO dto) {

                if (taskRepository.existsByTarefaIgnoreCase(dto.tarefa())) {
                        throw new TarefaDuplicadaException(
                                        "Já existe uma tarefa cadastrada com o nome: " + dto.tarefa());
                }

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

        @Transactional(readOnly = true)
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

        @Transactional(readOnly = true)
        public List<TaskResponseDTO> listarTarefas(
                        TaskStatus status,
                        Categoria categoria,
                        Prioridade prioridade) {
                Specification<Task> spec = Specification.allOf(
                                TaskSpecification.comStatus(status),
                                TaskSpecification.comCategoria(categoria),
                                TaskSpecification.comPrioridade(prioridade));

                return taskRepository.findAll(spec)
                                .stream()
                                .map(this::toResponseDTO)
                                .toList();
        }

        private TaskResponseDTO toResponseDTO(Task task) {
                return new TaskResponseDTO(
                                task.getId(),
                                task.getTarefa(),
                                task.getTaskStatus(),
                                task.getVencimento(),
                                task.getDescricao(),
                                task.getCategoria(),
                                task.getPrioridade());
        }

        @Transactional
        public TaskResponseDTO atualizarTarefa(Long id, TaskRequestDTO dto) {

                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada"));

                if (taskRepository.existsByTarefaIgnoreCaseAndIdNot(dto.tarefa(), id)) {
                        throw new TarefaDuplicadaException(
                                        "Já existe outra tarefa cadastrada com o nome: " + dto.tarefa());
                }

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

        @Transactional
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

        @Transactional
        public void excluirTarefa(Long id) {
                Task task = taskRepository.findById(id)
                                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada"));

                taskRepository.delete(task);

        }

        @Transactional
        public void excluirTodasTarefas(){
                taskRepository.deleteAll();
        }
}
