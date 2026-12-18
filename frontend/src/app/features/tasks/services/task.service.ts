import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Task, TaskFilters, TaskRequest } from '../models/task.model';
import { TaskStatus } from '../models/taskEnum.model';

@Injectable({ providedIn: 'root' })
export class TaskService {

    private readonly http = inject(HttpClient);
    private readonly apiUrl = 'http://localhost:8080/task';

    listarTarefas(filtros?:TaskFilters): Observable<Task[]> {
        let params = new HttpParams();

        if(filtros?.status){
            params = params.set('status', filtros.status)
        }

        if(filtros?.categoria){
            params = params.set('categoria', filtros.categoria);
        }

        if(filtros?.prioridade){
            params = params.set('prioridade', filtros.prioridade);
        }

        return this.http.get<Task[]>(this.apiUrl, {params})
    }

    buscarPorId(id: number): Observable<Task> {
        return this.http.get<Task>(`${this.apiUrl}/${id}`);
    }

    criarTarefa(payload: TaskRequest): Observable<Task> {
        return this.http.post<Task>(this.apiUrl, payload);
    }

    atualizarTarefa(id: number, payload: TaskRequest): Observable<Task>{
        return this.http.put<Task>(`${this.apiUrl}/${id}`, payload);
    }

    alterarStatus(id: number, status: TaskStatus): Observable<Task> {
        return this.http.patch<Task>(`${this.apiUrl}/${id}/status`, {status});
    }

    excluirTarefa(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

  
}