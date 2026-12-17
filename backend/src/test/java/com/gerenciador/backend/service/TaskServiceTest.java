package com.gerenciador.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;
import com.gerenciador.backend.dto.TaskRequestDTO;
import com.gerenciador.backend.dto.TaskResponseDTO;
import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;
import com.gerenciador.backend.model.Task;
import com.gerenciador.backend.model.TaskStatus;
import com.gerenciador.backend.repository.TaskRepository;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task task;
    private TaskRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        task = new Task(
                "Estudar Java",
                LocalDate.of(2026, 12, 20),
                "Estudar expressões lambda, Predicate e Function.",
                Categoria.ESTUDOS,
                Prioridade.ALTA);

        task.setId(1L);

        requestDTO = new TaskRequestDTO(
                "Estudar Java",
                "Estudar expressões lambda, Predicate e Function.",
                Categoria.ESTUDOS,
                LocalDate.of(2026, 12, 20),
                Prioridade.ALTA);
    }

    @Test
    @DisplayName("Deve criar a tarefa com sucesso")
    void deveCriarTarefaComSucesso() {
        when(taskRepository.existsByTarefaIgnoreCase(requestDTO.tarefa())).thenReturn(false);
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponseDTO resposta = taskService.criarTarefa(requestDTO);

        assertNotNull(resposta);
        assertEquals(1L, resposta.id());
        assertEquals("Estudar Java", resposta.tarefa());
        assertEquals("Estudar expressões lambda, Predicate e Function.", resposta.descricao());
        assertEquals(TaskStatus.PENDENTE, resposta.taskStatus());
        assertEquals(Categoria.ESTUDOS, resposta.categoria());
        assertEquals(LocalDate.of(2026, 12, 20), resposta.vencimento());
        assertEquals(Prioridade.ALTA, resposta.prioridade());

        verify(taskRepository, times(1)).existsByTarefaIgnoreCase(requestDTO.tarefa());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    @DisplayName("Deve listar todas as tarefas sem filtro")
    void deveListarTarefasSemFiltros() {
        when(taskRepository.findAll()).thenReturn(List.of(task));

        List<TaskResponseDTO> resposta = taskService.listarTarefas();

        assertNotNull(resposta);
        assertEquals(1, resposta.size());
        assertEquals(task.getId(), resposta.get(0).id());
        assertEquals(task.getTarefa(), resposta.get(0).tarefa());

        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve listar as tarefas aplicando os filtros")
    void deveListarTarefasComFiltros() {
        when(taskRepository.findAll(ArgumentMatchers.<Specification<Task>>any())).thenReturn(List.of(task));

        List<TaskResponseDTO> resposta = taskService.listarTarefas(
                TaskStatus.PENDENTE,
                Categoria.ESTUDOS,
                Prioridade.ALTA);

        assertNotNull(resposta);
        assertEquals(1, resposta.size());
        assertEquals("Estudar Java", resposta.get(0).tarefa());
        assertEquals(TaskStatus.PENDENTE, resposta.get(0).taskStatus());
        assertEquals(Categoria.ESTUDOS, resposta.get(0).categoria());
        assertEquals(Prioridade.ALTA, resposta.get(0).prioridade());

        verify(taskRepository, times(1)).findAll(ArgumentMatchers.<Specification<Task>>any());
    }

    @Test
    @DisplayName("Deve buscar tarefa por id")
    void deveBuscarTarefaPorId() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        TaskResponseDTO resposta = taskService.buscarPorId(1L);

        assertNotNull(resposta);
        assertEquals(1L, resposta.id());
        assertEquals("Estudar Java", resposta.tarefa());
        assertEquals(TaskStatus.PENDENTE, resposta.taskStatus());

        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve atualizar uma tarefa")
    void deveAtualizarTarefa() {
        TaskRequestDTO tarefaAtaulizada = new TaskRequestDTO(
                "Estudar Spring Boot",
                "Praticar testes unitários com JUnit 5 e Mockito.",
                Categoria.TRABALHO,
                LocalDate.of(2026, 12, 25),
                Prioridade.URGENTE);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.existsByTarefaIgnoreCaseAndIdNot(tarefaAtaulizada.tarefa(), 1l)).thenReturn(false);
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponseDTO resposta = taskService.atualizarTarefa(1l, tarefaAtaulizada);

        assertNotNull(resposta);
        assertEquals(1L, resposta.id());
        assertEquals("Estudar Spring Boot", resposta.tarefa());
        assertEquals("Praticar testes unitários com JUnit 5 e Mockito.", resposta.descricao());
        assertEquals(Categoria.TRABALHO, resposta.categoria());
        assertEquals(LocalDate.of(2026, 12, 25), resposta.vencimento());
        assertEquals(Prioridade.URGENTE, resposta.prioridade());

        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).existsByTarefaIgnoreCaseAndIdNot(tarefaAtaulizada.tarefa(), 1L);
        verify(taskRepository, times(1)).save(task);

    }

    @Test
    @DisplayName("Deve alterar o status de uma tarefa")
    void alterarStatusTarefa() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponseDTO resposta = taskService.alterarStatus(1L, TaskStatus.CONCLUIDO);

        assertNotNull(resposta);
        assertEquals(1L, resposta.id());
        assertEquals(TaskStatus.CONCLUIDO, resposta.taskStatus());

        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    @DisplayName("Deve excluir uma tarefa")
    void deveExcluirTarefa() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskService.excluirTarefa(1L);

        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).delete(task);
    }

    @Test
    @DisplayName("Deve excluir todas as tarefas")
    void deveExcluirTodasTarefas(){
        taskService.excluirTodasTarefas();
        
        verify(taskRepository, times(1)).deleteAll();
    }

}

/*
 // ==================== CAMINHOS DE ERRO ====================
    @Test
    @DisplayName("Deve lançar TarefaNaoEncontradaException ao buscar ID inexistente")
    void deveLancarExcecaoAoBuscarPorIdInexistente() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        // Act & Assert
        assertThrows(TarefaNaoEncontradaException.class, () -> taskService.buscarPorId(99L));
        verify(taskRepository, times(1)).findById(99L);
    }
    @Test
    @DisplayName("Deve lançar TarefaNaoEncontradaException ao atualizar ID inexistente")
    void deveLancarExcecaoAoAtualizarIdInexistente() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        // Act & Assert
        assertThrows(TarefaNaoEncontradaException.class, () -> taskService.atualizarTarefa(99L, requestDTO));
        verify(taskRepository, times(1)).findById(99L);
        verify(taskRepository, never()).existsByTarefaIgnoreCaseAndIdNot(any(), any());
        verify(taskRepository, never()).save(any(Task.class));
    }
    @Test
    @DisplayName("Deve lançar TarefaNaoEncontradaException ao alterar status de ID inexistente")
    void deveLancarExcecaoAoAlterarStatusDeIdInexistente() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        // Act & Assert
        assertThrows(
                TarefaNaoEncontradaException.class,
                () -> taskService.alterarStatus(99L, TaskStatus.EM_ANDAMENTO));
        verify(taskRepository, times(1)).findById(99L);
        verify(taskRepository, never()).save(any(Task.class));
    }
    @Test
    @DisplayName("Deve lançar TarefaNaoEncontradaException ao excluir ID inexistente")
    void deveLancarExcecaoAoExcluirIdInexistente() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        // Act & Assert
        assertThrows(TarefaNaoEncontradaException.class, () -> taskService.excluirTarefa(99L));
        verify(taskRepository, times(1)).findById(99L);
        verify(taskRepository, never()).delete(any(Task.class));
    }
    @Test
    @DisplayName("Deve lançar TarefaDuplicadaException ao criar tarefa com nome já existente")
    void deveLancarExcecaoAoCriarTarefaDuplicada() {
        // Arrange
        when(taskRepository.existsByTarefaIgnoreCase(requestDTO.tarefa())).thenReturn(true);
        // Act & Assert
        assertThrows(TarefaDuplicadaException.class, () -> taskService.criarTarefa(requestDTO));
        verify(taskRepository, times(1)).existsByTarefaIgnoreCase(requestDTO.tarefa());
        verify(taskRepository, never()).save(any(Task.class));
    }
    @Test
    @DisplayName("Deve lançar TarefaDuplicadaException ao atualizar tarefa com nome já existente em outra tarefa")
    void deveLancarExcecaoAoAtualizarTarefaComNomeDuplicado() {
        // Arrange
        TaskRequestDTO dtoDuplicado = new TaskRequestDTO(
                "Tarefa Já Existente",
                "Descrição qualquer",
                Categoria.PESSOAL,
                LocalDate.of(2026, 12, 22),
                Prioridade.MEDIA);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.existsByTarefaIgnoreCaseAndIdNot(dtoDuplicado.tarefa(), 1L)).thenReturn(true);
        // Act & Assert
        assertThrows(TarefaDuplicadaException.class, () -> taskService.atualizarTarefa(1L, dtoDuplicado));
        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).existsByTarefaIgnoreCaseAndIdNot(dtoDuplicado.tarefa(), 1L);
        verify(taskRepository, never()).save(any(Task.class));
    }
}
 */
