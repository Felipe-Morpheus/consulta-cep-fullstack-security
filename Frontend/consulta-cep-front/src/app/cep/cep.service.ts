import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface EnderecoResponse {
  id?: number;
  cep: string;
  logradouro: string;
  complemento?: string;
  bairro: string;
  localidade: string; 
  uf: string;
  dataConsulta: string; 
}

@Injectable({
  providedIn: 'root'
})
export class CepService {
  private apiUrl = 'http://localhost:8080/api/cep';

  constructor(private http: HttpClient) {}

  consultarCep(cep: string): Observable<EnderecoResponse> {
    const token = localStorage.getItem('token');
    console.log('1. Token recuperado:', token);
    console.log('2. Token existe?', !!token);
    
    const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);
    console.log('3. Header Authorization:', headers.get('Authorization'));
    
    // Chama O backend
    return this.http.get<EnderecoResponse>(`${this.apiUrl}/${cep}`, { headers });
  }
}