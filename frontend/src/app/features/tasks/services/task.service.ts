import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Task, TaskFilters, TaskRequest } from '../models/task.model';
import { TaskStatus } from '../models/taskEnum.model';

@Injectable({ providedIn: 'root' })

export class TaskService {

    private tasks: Task[] = [];

    criarTarefa(nomeTarefa: string | null): Task {
        if (nomeTarefa === null || nomeTarefa.trim() === "") {
            throw new Error('O nome da tarefa é obrigatório.')
        }
        const tarefa: Task = {
            id: crypto.randomUUID(),
            nome: nomeTarefa,
            dataCriacao: new Date(),
            status: TaskStatus.PENDENTE
        }
        this.tasks.push(tarefa);
        return tarefa;
    }

    obterTarefas(): Task[]{
        return structuredClone(this.tasks);
    }
}