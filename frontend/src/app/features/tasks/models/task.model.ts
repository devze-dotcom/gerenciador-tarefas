import { Categoria, Prioridade, TaskStatus } from "./taskEnum.model";

export interface Task{

    id: number;
    tarefa: string;
    taskStatus:TaskStatus;
    vencimento: string;
    descricao: string;
    categoria: Categoria;
    prioridade: Prioridade;
}

export interface TaskRequest{
    tarefa: string;
    descricao?: string;
    categoria: Categoria;
    vencimento: string;
    prioridade: Prioridade;
}

export interface TaskFilters {
    status?: TaskStatus;
    categoria?: Categoria;
    prioridade?: Prioridade;
}