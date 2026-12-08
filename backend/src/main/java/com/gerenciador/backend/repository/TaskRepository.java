package com.gerenciador.backend.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.gerenciador.backend.model.Task;



public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {
   boolean existsByTarefaIgnoreCase(String tarefa);
   boolean existsByTarefaIgnoreCaseAndIdNot(String tarefa, Long id);

   
}
