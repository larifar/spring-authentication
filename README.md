# 🔐 Autenticação Segura com Spring Boot 3 + Spring Security 6 + JWT
Implementação de autenticação segura utilizando Spring Boot 3, Spring Security 6 e JSON Web Token (JWT).
O projeto segue boas práticas de segurança, incluindo conceitos da OWASP, criptografia de senhas e arquitetura stateless para APIs REST.

## 🚀 Tecnologias Utilizadas
- Java 17+
- Spring Boot 3
- Spring Security 6
- Spring Web
- Spring Data JPA
- PostgreSQL (banco de dados)
- JWT (jjwt-api, jjwt-impl, jjwt-jackson)
- BCryptPasswordEncoder (criptografia de senhas)
- OWASP Security Protocols
- Postman (testes de API)

## 📚 Aprendizados
- Funcionamento da arquitetura de segurança no Spring Boot.
- Papel do SecurityFilterChain e como ele processa as requests.
- Diferença entre autenticação com sessão e autenticação stateless com JWT.
- Como customizar o SecurityFilterChain para:
  - Desabilitar CSRF.
  - Configurar política de sessão stateless.
  - Definir rotas públicas e privadas.
  - Adicionar filtros customizados (JWT Filter).
- Funcionamento do AuthenticationProvider e AuthenticationManager.
- Criação de UserDetailsService customizado.
- Criptografia de senhas com BCryptPasswordEncoder.
- Geração e validação de tokens JWT.
- Implementação de filtros personalizados com OncePerRequestFilter.
- Aplicação de conceitos OWASP para evitar vulnerabilidades comuns.

## Como usar

### 1 Clonar o repositório
```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
cd seu-repositorio
```

### 2 Editar application.properties
```
server.port=8000
spring.datasource.url=jdbc:postgresql://localhost:5432/seu-banco
spring.datasource.username=seu-user
spring.datasource.password=sua-senha
spring.datasource.driver-class-name=org.postgresql.Driver
```

### Rodar a aplicação
```bash
mvn spring-boot:run
```

### Endpoints
| Método | Endpoint    | Autenticação | Descrição                     |
| ------ | ----------- | ------------ | ----------------------------- |
| POST   | `/api/users/register` | ❌ Não        | Cadastrar novo usuário        |
| POST   | `/api/users/login`    | ❌ Não        | Autenticar e receber JWT      |
| GET    | `/api/users`    | ✅ JWT        | String de exemplo     |

### 📌 Testando no Postman
- Registrar usuário: 
POST http://localhost:8000/api/user/register

```json
{
  "username": "user",
  "password": "123456"
}
```
- Fazer login: 
POST http://localhost:8000/api/user/login

```json
{
  "username": "user",
  "password": "123456"
}
```
Resposta:
```
eyJhbGciOiJIUzI1NiIs...
```
- Acessar rota protegida: 
GET http://localhost:8000/api/user
Header:
Authorization: Bearer SEU_TOKEN

