package com.gerenciador.backend.repository.specification;

import org.springframework.data.jpa.domain.Specification;

import com.gerenciador.backend.model.Categoria;
import com.gerenciador.backend.model.Prioridade;
import com.gerenciador.backend.model.Task;
import com.gerenciador.backend.model.TaskStatus;

public class TaskSpecification {
    
    private TaskSpecification(){}

    public static Specification<Task> comStatus (TaskStatus status){
        if(status == null){
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(root.get("taskStatus"), status);
    }

    public static Specification<Task> comCategoria (Categoria categoria){
        if(categoria == null){
            return Specification.unrestricted();
        } 
        return (root, query, cb) -> cb.equal(root.get("categoria"), categoria);
    }

    public static Specification<Task> comPrioridade (Prioridade prioridade){
        if(prioridade == null){
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(root.get("prioridade"), prioridade);
    }
}
