package com.gerenciador.backend.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.gerenciador.backend.model.Task;



public interface TaskRepository extends JpaRepository<Task, Long> {
  
}
