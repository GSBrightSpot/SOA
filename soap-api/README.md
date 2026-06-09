# BrightSpot SOAP API

Serviço SOAP desenvolvido para a Global Solution 2026.1 de SOA, no tema **Space Connect**. O projeto modela um ecossistema de monitoramento ambiental inspirado em exploração espacial, com processamento de telemetrias, consulta de alertas históricos e integração com Discord para notificação de ocorrências críticas.

<h2 id="info">Informações</h2>

| Campo            | Valor                                  |
| ---------------- | -------------------------------------- |
| **Projeto**      | BrightSpot SOAP - GS                   |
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

O BrightSpot SOAP expõe serviços para:

- processar telemetrias de gadgets com classificação de risco;
- consultar alertas históricos por gadget;
- persistir e recuperar dados em Oracle Database;
- notificar eventos críticos via Discord Webhook;
- disponibilizar WSDL para consumo por ferramentas SOAP.

## Tecnologias

- Java 21
- JAX-WS / Jakarta XML Web Services
- Oracle Database
- JDBC
- Maven
- Discord Webhook para integrações externas

## Como executar

### Pré-requisitos

- Java 21
- Maven
- Banco Oracle acessível
- Variáveis de ambiente configuradas

### Variáveis necessárias

```bash
DB_URL=jdbc:oracle:thin:@//HOST:PORT/SERVICE_NAME
DB_USER=seu_usuario
DB_PASSWORD=sua_senha
DISCORD_WEBHOOK_URL=https://discord.com/api/webhooks/...
```
> [Como criar um webhook no Discord](https://support.discord.com/hc/en-us/articles/228383668-Intro-to-Webhooks)

### Subir o serviço SOAP

Execute a classe `br.com.brightspot.soap.MainSoapServer` pela IDE ou pelo terminal:

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="br.com.brightspot.soap.MainSoapServer"
```

Ao iniciar, o servidor publica os endpoints em:

- `http://localhost:8081/ws/telemetria`
- `http://localhost:8081/ws/alertas`

### Acesso ao WSDL

- Telemetria: `http://localhost:8081/ws/telemetria?wsdl`
- Alertas: `http://localhost:8081/ws/alertas?wsdl`

## Serviços SOAP

### Telemetria

| Operação              | Descrição                                              |
| --------------------- | ------------------------------------------------------ |
| `ProcessarTelemetria` | Processa leituras do gadget e retorna o nível de risco |

**Parâmetros de entrada**

- `gadgetId`
- `temperatura`
- `umidade`
- `luminosidade`
- `gases`
- `vibracao`
- `origemCaixaPreta`

**Resposta**

- `nivelRisco`
- `mensagemIa`

**Regras de processamento**

- `CRITICO` quando gases, temperatura ou vibração ultrapassam limites severos;
- `ATENCAO` quando há anomalias operacionais;
- `NORMAL` quando as leituras permanecem dentro da faixa segura.
  
**Exemplo de requisição SOAP para ProcessarTelemetria**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:tel="http://brightspot.com.br/ws/telemetria">
    <soapenv:Header/>
    <soapenv:Body>
        <tel:ProcessarTelemetria>
            <gadgetId>2</gadgetId>
            <temperatura>46.5</temperatura>
            <umidade>65.0</umidade>
            <luminosidade>450.0</luminosidade>
            <gases>16.0</gases>
            <vibracao>20.0</vibracao>
            <origemCaixaPreta>0</origemCaixaPreta>
        </tel:ProcessarTelemetria>
    </soapenv:Body>
</soapenv:Envelope>
```

### Alertas

| Operação           | Descrição                                 |
| ------------------ | ----------------------------------------- |
| `ConsultarAlertas` | Retorna o histórico de alertas por gadget |

**Parâmetro de entrada**

- `gadgetId`

**Campos retornados**

- `id`
- `gadgetId`
- `nivelRisco`
- `mensagemIa`
- `acaoSugerida`
- `dataAlerta`

**Exemplo de requisição SOAP para ConsultarAlertas**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:tel="http://brightspot.com.br/ws/alertas">
    <soapenv:Header/>
    <soapenv:Body>
        <tel:ConsultarAlertas>
            <gadgetId>1</gadgetId>
        </tel:ConsultarAlertas>
    </soapenv:Body>
</soapenv:Envelope>
```

## Integração entre serviços

O serviço SOAP de telemetria aciona o Discord via webhook quando identifica cenários `CRITICO` ou `ATENCAO`. Isso demonstra a integração com um serviço externo e reforça o fluxo de comunicação entre sistemas distribuídos.

## Estrutura principal

```text
soap-api/
├── pom.xml
├── README.md
├── src/
│   └── main/
│       └── java/br/com/brightspot/soap/
│           ├── MainSoapServer.java
│           ├── config/
│           │   └── DatabaseConnection.java
│           ├── integration/
│           │   └── DiscordNotifier.java
│           ├── model/
│           │   ├── Alerta.java
│           │   └── TelemetriaResponse.java
│           ├── repository/
│           │   └── AlertaRepository.java
│           └── service/
│               ├── AlertaService.java
│               └── TelemetriaService.java
```

## Banco de dados

O módulo SOAP utiliza a tabela `bs_alertas` para persistência e consulta do histórico de alertas.

### Consulta principal

- `AlertaRepository.buscarAlertasPorGadget(Long gadgetId)`

### Colunas utilizadas

- `id`
- `gadget_id`
- `nivel_risco`
- `mensagem_ia`
- `acao_sugerida`
- `data_alerta`