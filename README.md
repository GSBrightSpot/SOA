# Projeto de Arquitetura Orientada a Serviços (SOA)

## Mais detalhes

Cada microsserviço possui sua própria documentação detalhada com endpoints, operações SOAP e estrutura de diretórios.

* [Documentação da API REST](./rest-api/README.md)
* [Documentação do Serviço SOAP](./soap-api/README.md)


## Informações

| Campo            | Valor                                  |
| ---------------- | -------------------------------------- |
| **Curso**        | Engenharia de Software                 |
| **Disciplina**   | Arquitetura Orientada a Serviços (SOA) |
| **Professor(a)** | SALATIEL LUZ MARINHO                   |
| **Turma**        | 3ESPX                                  |
| **Instituição**  | FIAP                                   |

### Equipe

| Integrante                   | RM     |
| ---------------------------- | ------ |
| Augusto Barcelos Barros      | 565065 |
| Caio Felipe de Lima Bezerra  | 556197 |
| Juan Francisco Alves Muradas | 555541 |
| Lucas Derenze Simidu         | 555931 |
| Sofia Fernandes              | 554873 |

## Arquitetura do Projeto

A solução é dividida nas seguintes pastas, representando microsserviços independentes que compartilham o mesmo banco de dados Oracle:

* **`rest-api/`**: API REST responsável pelo gerenciamento de usuários, autenticação JWT, e CRUD completo de gadgets, telemetrias e alertas.
* **`soap-api/`**: Serviço SOAP responsável pelo processamento das regras de telemetria, classificação de risco e notificação em tempo real via Discord.

### Diagrama de Código
![Diagrama de Código](./imgs/DiagramaCódigo.png)

### Diagrama de Componentes
![Diagrama de Arquitetura](./imgs/DiagramaLógico.png)


## Tecnologias Globais Utilizadas

* **Linguagem**: Java 21
* **Microsserviço REST**: Spring Boot 4.0.5, Spring Security (JWT), Spring Data JPA, Flyway, Swagger/OpenAPI.
* **Microsserviço SOAP**: JAX-WS / Jakarta XML Web Services, Integração HTTP (Discord Webhook), JDBC.
* **Persistência**: Oracle Database.
* **Gerenciador de Dependências**: Maven.

## Pré-requisitos e Configuração

Antes de iniciar os microsserviços, certifique-se de ter o **Java 21**, **Maven** e um banco **Oracle** disponíveis. 

Configure as seguintes variáveis de ambiente no seu sistema:



```bash
DB_URL=jdbc:oracle:thin:@//HOST:PORT/SERVICE_NAME
DB_USER=seu_usuario
DB_PASSWORD=sua_senha
JWT_SECRET=seu_segredo_jwt
DISCORD_WEBHOOK_URL=[https://discord.com/api/webhooks/](https://discord.com/api/webhooks/)...

```

## Como Executar

### 1. Subindo a API REST (Porta 8080)

A API REST gerencia a base de dados utilizando o Flyway para criar e popular as tabelas iniciais.

```bash
cd rest-api
# Linux / macOS
./mvnw spring-boot:run
# Windows
.\mvnw.cmd spring-boot:run

```

* **Swagger UI:** `http://localhost:8080/swagger-ui`

### 2. Subindo o Serviço SOAP (Porta 8081)

O serviço SOAP deve ser inicializado através da classe principal `MainSoapServer`, via IDE ou terminal:

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="br.com.brightspot.soap.MainSoapServer"
```

Após iniciado, os contratos WSDL ficarão disponíveis em:

* **Telemetria:** `http://localhost:8081/ws/telemetria?wsdl`
* **Alertas:** `http://localhost:8081/ws/alertas?wsdl`

