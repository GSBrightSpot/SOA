# BrightSpot API

API REST desenvolvida para a Global Solution 2026.1 de SOA, no tema Space Connect. O projeto modela um ecossistema de monitoramento ambiental inspirado em exploração espacial, com cadastro de gadgets, telemetrias e alertas, além de autenticação JWT.

<h2 id="info">Informações</h2>

| Campo            | Valor                                  |
| ---------------- | -------------------------------------- |
| **Projeto**      | BrightSpot API - GS                    |
| **Curso**        | Engenharia de Software                 |
| **Disciplina**   | Arquitetura Orientada a Serviços (SOA) |
| **Professor(a)** | SALATIEL LUZ MARINHO                   |
| **Turma**        | 3ESPX                                  |
| **Instituição**  | FIAP                                   |

<h2 id="equipe">Equipe</h2>

| Integrante                   | RM     |
| ---------------------------- | ------ |
| Augusto Barcelos Barros      | 565065 |
| Caio Felipe de Lima Bezerra  | 556197 |
| Juan Francisco Alves Muradas | 555541 |
| Lucas Derenze Simidu         | 555931 |
| Sofia Fernandes              | 554873 |

## Visão geral

O BrightSpot expõe recursos para:

- autenticar usuários com JWT;
- gerenciar gadgets com CRUD completo;
- registrar e consultar telemetrias;
- registrar e consultar alertas gerados para cada gadget;
- documentar a API com Swagger/OpenAPI.

## Tecnologias

- Java 21
- Spring Boot 4.0.5
- Spring Web MVC
- Spring Security
- Spring Data JPA
- Flyway
- Oracle Database
- JWT com java-jwt
- Swagger/OpenAPI com springdoc
- Lombok
- Maven

## Como executar

### Pré-requisitos

- Java 21
- Maven ou o wrapper `mvnw`
- Banco Oracle acessível
- Variáveis de ambiente configuradas

### Variáveis necessárias

```bash
DB_URL=jdbc:oracle:thin:@//HOST:PORT/SERVICE_NAME
DB_USER=seu_usuario
DB_PASSWORD=sua_senha
JWT_SECRET=seu_segredo_jwt
```

### Subir a aplicação

No Linux/macOS:

```bash
./mvnw spring-boot:run
```

No Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### Acesso

- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui`

## Autenticação

O projeto usa JWT Bearer Token.

Endereços públicos:

- `POST /auth/login`
- `POST /auth/cadastro`
- `/v3/api-docs/**`
- `/swagger-ui/**`

Os demais endpoints exigem:

```http
Authorization: Bearer <token>
```

## Endpoints

### Autenticação

| Método | Endpoint         | Descrição                           |
| ------ | ---------------- | ----------------------------------- |
| POST   | `/auth/login`    | Realiza login e retorna o token JWT |
| POST   | `/auth/cadastro` | Cadastra um novo usuário            |

### Gadgets

| Método | Endpoint        | Descrição                   |
| ------ | --------------- | --------------------------- |
| GET    | `/gadgets`      | Lista gadgets com paginação |
| GET    | `/gadgets/{id}` | Busca um gadget por id      |
| POST   | `/gadgets`      | Cria um gadget              |
| PUT    | `/gadgets/{id}` | Atualiza um gadget          |
| DELETE | `/gadgets/{id}` | Remove um gadget            |

### Telemetrias

| Método | Endpoint                         | Descrição                                      |
| ------ | -------------------------------- | ---------------------------------------------- |
| GET    | `/telemetrias`                   | Lista telemetrias com paginação                |
| GET    | `/telemetrias/gadget/{gadgetId}` | Lista telemetrias de um gadget com paginação   |
| GET    | `/telemetrias/{id}`              | Busca uma telemetria por id                    |
| POST   | `/telemetrias`                   | Cria uma telemetria e realiza análise com a IA |
| PUT    | `/telemetrias/{id}`              | Atualiza uma telemetria                        |
| DELETE | `/telemetrias/{id}`              | Remove uma telemetria                          |

### Alertas

| Método | Endpoint                     | Descrição                                |
| ------ | ---------------------------- | ---------------------------------------- |
| GET    | `/alertas`                   | Lista alertas com paginação              |
| GET    | `/alertas/gadget/{gadgetId}` | Lista alertas de um gadget com paginação |
| GET    | `/alertas/{id}`              | Busca um alerta por id                   |
| POST   | `/alertas`                   | Cria um alerta                           |
| PUT    | `/alertas/{id}`              | Atualiza um alerta                       |
| DELETE | `/alertas/{id}`              | Remove um alerta                         |

## Estrutura principal

```text
BrightSpot/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/br/com/brightspot/
│   │   │   ├── BrightSpotApplication.java
│   │   │   └── api/
│   │   │       ├── config/        # Segurança e OpenAPI
│   │   │       ├── controller/    # Endpoints REST
│   │   │       ├── dto/           # Request/Response DTOs
│   │   │       ├── domain/        # Entidades JPA
│   │   │       ├── exception/     # Tratamento global de exceções
│   │   │       ├── repository/    # Acesso a dados (Spring Data JPA)
│   │   │       ├── security/      # JWT e autenticação
│   │   │       └── service/       # Regras de negócio
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       └── db/
│   │           ├── migration/     # Flyway V1, V2...
│   │           └── testdata/      # Dados Mockados
│   └── test/java/br/com/brightspot/
│       └── BrightSpotApplicationTests.java
└── target/
```

## Banco de dados e migrações

As tabelas principais são criadas via Flyway:

- [`V1__create_users.sql`](src/main/resources/db/migration/V1__create_users.sql)
- [`V2__create_tables.sql`](src/main/resources/db/migration/V2__create_tables.sql)

Os dados mockados ficam em:

- [`V999__insert_dados_mock.sql`](src/main/resources/db/testdata/V999__insert_dados_mock.sql)

A configuração do ambiente de desenvolvimento usa:

- [`src/main/resources/application-dev.properties`](src/main/resources/application-dev.properties)
