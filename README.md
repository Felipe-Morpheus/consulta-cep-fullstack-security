🔐 Consulta CEP - Fullstack (Spring Boot + Angular)

Sistema fullstack de consulta de CEP com autenticação JWT, consumo da API ViaCEP e persistência de histórico por usuário.

📁 Arquitetura do Projeto
🧠 Backend (Spring Boot)

Arquitetura em camadas, com separação clara de responsabilidades.

src/main/java/com/consulta/Consulta_cep_api/

├── config/        → Configurações globais (CORS, Beans, MVC)
├── controller/    → Endpoints REST (Auth, Usuário, CEP)
├── dto/           → Objetos de transferência de dados
├── entity/        → Entidades JPA (Usuario, Registro, etc.)
├── exception/     → Tratamento global de exceções
├── repository/    → Acesso ao banco de dados
├── security/      → JWT, filtros e configuração Spring Security
└── service/       → Regras de negócio da aplicação
🌐 Frontend (Angular)
src/app/

├── auth/        → Login e autenticação JWT
├── cep/         → Consulta de CEP e integração com backend
├── models/      → Interfaces e tipos (Login, Response etc.)
├── pages/       → Telas principais (Login, Home)
└── services/    → Serviços HTTP auxiliares
⚙️ Funcionalidades
🔐 Autenticação com JWT (Spring Security)
👤 Cadastro e login de usuários
📍 Consulta de CEP via API externa (ViaCEP)
💾 Registro automático de consultas por usuário logado
🔒 Rotas protegidas no frontend (Angular)
🔄 Comunicação fullstack via REST API
🧪 Validação e testes
Postman → testes de autenticação e endpoints
PostgreSQL → verificação de persistência dos dados
DevTools (Browser) → comunicação Angular ↔ API
Console Angular → debug das requisições HTTP
🚀 Como executar o projeto
🗄️ Banco de dados (PostgreSQL)
CREATE DATABASE cepdb;
⚙️ Backend (Spring Boot)

O backend é executado diretamente pela IDE (IntelliJ IDEA):

Executar a classe principal:
ConsultaCepApiApplication
Ou clicar em Run ▶️ no IntelliJ

O banco deve estar rodando e configurado no application.properties.

🌐 Frontend (Angular)
npm install
ng serve -o
🔗 Endpoints principais
Método	Endpoint	Segurança	Descrição
POST	/auth/login	Público	Autenticação e geração de JWT
GET	/api/cep/{cep}	Bearer Token	Consulta CEP e salva histórico
🧱 Tecnologias utilizadas
Backend
Java 21
Spring Boot
Spring Security
JWT
Hibernate / JPA
PostgreSQL
Frontend
Angular 18 (Standalone)
TypeScript
HttpClient
Ferramentas
IntelliJ IDEA
Postman
PostgreSQL
Chrome DevTools
📌 Observações do projeto
Arquitetura baseada em camadas (Controller → Service → Repository)
Segurança com JWT Stateless
Integração com API externa ViaCEP
Persistência de histórico por usuário autenticado