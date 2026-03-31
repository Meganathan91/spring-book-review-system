
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
})

export class BaseService<T> {

    protected baseUrl = 'http://localhost:8080/api';

    constructor(protected http: HttpClient) {}

      protected getAll(endpoint: string): Observable<T[]> {
        return this.http.get<T[]>(`${this.baseUrl}/${endpoint}`);
      }

      protected getById(endpoint: string, id: number): Observable<T> {
        return this.http.get<T>(`${this.baseUrl}/${endpoint}/${id}`);
      }

      protected create(endpoint: string, data: T): Observable<T> {
        return this.http.post<T>(`${this.baseUrl}/${endpoint}`, data);
      }

      protected update(endpoint: string, id: number, data: T): Observable<T> {
        return this.http.put<T>(`${this.baseUrl}/${endpoint}/${id}`, data);
      }

      protected delete(endpoint: string, id: number): Observable<any> {
        return this.http.delete(`${this.baseUrl}/${endpoint}/${id}`);
      }
}
