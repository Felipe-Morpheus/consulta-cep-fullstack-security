import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { CepService, EnderecoResponse } from '../cep.service';  // ← IMPORTA A INTERFACE

@Component({
  selector: 'app-consulta-cep',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './consulta-cep.component.html',
  styleUrl: './consulta-cep.component.css'
})
export class ConsultaCepComponent {
  cep: string = '';
  endereco: EnderecoResponse | null = null;  // ← USA A INTERFACE AQUI
  carregando: boolean = false;

  constructor(
    private cepService: CepService,
    private router: Router
  ) {}

  consultar() {
    if (!this.cep || this.cep.length < 8) {
      alert('Digite um CEP válido com 8 dígitos');
      return;
    }

    this.carregando = true;
    this.endereco = null;

    this.cepService.consultarCep(this.cep).subscribe({
      next: (dados: EnderecoResponse) => {
        this.endereco = dados;
        this.carregando = false;
        alert('Consulta salva com sucesso!');
      },
      error: (erro: any) => {
        console.error('Erro:', erro);
        alert('Erro ao consultar CEP');
        this.carregando = false;
      }
    });
  }

  voltar() {
    this.router.navigate(['/home']);
  }

  logout() {
    localStorage.removeItem('token');
    this.router.navigate(['/login']);
  }
}