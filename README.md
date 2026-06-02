
# 🔐 Consulta CEP - Fullstack com Spring Boot + Angular

Projeto completo de consulta de CEP com autenticação JWT, desenvolvido para estudos fullstack.

---

## 📁 Estrutura do Projeto

### Backend (Spring Boot)
src/main/java/com/consulta/Consulta_cep_api/
├── Config/ # Configurações CORS
├── Controller/ # AuthController, RegistroController
├── DTO/ # LoginRequest, LoginResponse, RegistroResponse
├── Entity/ # Usuario, Registro
├── Exception/ # Tratamento de erros
├── Repository/ # UsuarioRepository, RegistroRepository
├── Security/ # JwtService, SecurityConfig
└── Service/ # AuthService, RegistroService


### Frontend (Angular)
src/app/
├── auth/ # AuthService (login JWT)
├── cep/ # CepService + componente consulta-cep
├── models/ # LoginRequest, LoginResponse
├── pages/ # LoginComponent, HomeComponent
└── services/ # Serviços auxiliares



---

## ✅ Funcionalidades

- Login com **JWT** (Spring Security)
- Consulta de CEP via **ViaCEP**
- **Registro automático** da consulta no banco (relacionado ao usuário logado)
- Frontend Angular com rotas protegidas

---

## 🧪 Testes realizados

| Ferramenta | O que foi testado |
|------------|-------------------|
| **Postman** | Endpoints `/auth/login` e `/api/cep/{cep}` |
| **Console PostgreSQL** | Visualização das tabelas criadas automaticamente |
| **Navegador (F12)** | Comunicação frontend ↔ backend, token JWT |
| **Console Angular** | Logs e depuração |

---

## 🚀 Como executar

### 1. Banco de Dados (PostgreSQL)

```sql
CREATE DATABASE cepdb;
As tabelas usuario e registro são criadas automaticamente pelo Hibernate.

2. Backend (Spring Boot)
Configure o application.properties:

properties
spring.datasource.url=jdbc:postgresql://localhost:5432/cepdb
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=SUA_CHAVE_SECRETA
jwt.expiration=86400000

cep.api.base-url=https://viacep.com.br/ws/
Execute:

bash
cd backend
./gradlew bootRun
3. Frontend (Angular)
bash
cd frontend
npm install
ng serve -o
🔗 Endpoints Principais
Método	Endpoint	Autenticação	Descrição
POST	/auth/login	❌	Login - retorna token JWT
GET	/api/cep/{cep}	✅ Bearer Token	Consulta CEP e salva histórico
📦 Tecnologias
Camada	Tecnologias
Backend	Java 21, Spring Boot, Spring Security, JWT, Hibernate, PostgreSQL
Frontend	Angular 18 (Standalone), TypeScript
Banco	PostgreSQL
Testes	Postman, Console SQL, DevTools