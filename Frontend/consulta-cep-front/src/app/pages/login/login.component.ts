import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { LoginRequest } from '../../models/login-request';
import { LoginResponse } from '../../models/login-response';
import { Router } from '@angular/router';  //  IMPORTA O ROUTER

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  email = '';
  senha = '';

  constructor(
    private authService: AuthService,
    private router: Router  //  INJETA O ROUTER
  ) {}

  entrar() {
    const request: LoginRequest = {
      email: this.email,
      senha: this.senha
    };

    this.authService.login(request).subscribe({
      next: (response: LoginResponse) => {
        console.log('Login bem-sucedido:', response);
        localStorage.setItem('token', response.token);
        
        // ESTA LINHA PARA REDIRECIONAR
        this.router.navigate(['/home']);
      },
      error: (erro: any) => {
        console.error('Erro no login:', erro);
        alert('Email ou senha inválidos');
      }
    });
  }
}