import { TaskStatus } from "./taskEnum.model";

export interface Task{

    id: string;
    nome: string;
    dataCriacao: Date;
    status: TaskStatus;
}