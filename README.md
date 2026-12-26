<div align="center">

<img width="1774" height="887" alt="telemetry-banner" src="https://github.com/user-attachments/assets/212d6145-c136-4f1a-9665-c82260a4dae8" />


# TELEMETRY SERVICE

## Telemetria veicular orientada a eventos

![Java](https://img.shields.io/badge/Java-17-173C50?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.1-173C50?style=for-the-badge&logo=springboot&logoColor=white)
![Kafka](https://img.shields.io/badge/Apache_Kafka-173C50?style=for-the-badge&logo=apachekafka&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-173C50?style=for-the-badge&logo=docker&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-173C50?style=for-the-badge&logo=gradle&logoColor=white)

![Status](https://img.shields.io/badge/Status-Em_desenvolvimento-007D78?style=flat-square)

**Microsserviços | API REST | Event-Driven Architecture**

[Sobre](#sobre-o-projeto) ·
[Arquitetura](#arquitetura-da-solução) ·
[Tecnologias](#tecnologias) ·
[Execução](#como-executar) ·
[Documentação](#documentação-da-api)

</div>

---

## Índice

- [01. Sobre o projeto](#sobre-o-projeto)
- [02. Contexto e regra de negócio](#contexto-e-regra-de-negócio)
- [03. Arquitetura da solução](#arquitetura-da-solução)
- [04. Tecnologias](#tecnologias)
- [05. Estrutura do projeto](#estrutura-do-projeto)
- [06. Como executar](#como-executar)
- [07. Documentação da API](#documentação-da-api)
- [08. Apache Kafka](#apache-kafka)
- [09. Persistência de dados](#persistência-de-dados)
- [10. Testes e qualidade de código](#testes-e-qualidade-de-código)
- [11. Testes funcionais com Postman](#testes-funcionais-com-postman)
- [12. Observabilidade](#observabilidade)
- [13. Resiliência e idempotência](#resiliência-e-idempotência)
- [14. CI/CD](#cicd)
- [15. AWS](#aws)
- [16. Conceitos técnicos](#conceitos-técnicos)
- [17. Evolução do projeto](#evolução-do-projeto)
- [18. Referências](#referências)
- [19. Autora](#autora)

---

## Sobre o projeto

O **Telemetry Service** é um projeto de desenvolvimento
backend voltado ao monitoramento de veículos, utilizando
microsserviços e comunicação orientada a eventos.
A proposta é simular um cenário de telemetria veicular,
no qual informações são recebidas, validadas, transmitidas
e processadas por serviços independentes.
O projeto tem como objetivo explorar, de forma prática,
tecnologias e conceitos utilizados no desenvolvimento
de sistemas distribuídos.
O desenvolvimento será realizado de maneira incremental,
priorizando simplicidade, qualidade de código,
manutenibilidade e testes automatizados.

> Projeto independente, desenvolvido para fins de estudo
> e aprimoramento profissional.

## Contexto e regra de negócio

A telemetria veicular permite coletar e transmitir
informações sobre veículos à distância.
Essas informações podem auxiliar no monitoramento
de frotas, na identificação de comportamentos de risco
e na segurança dos motoristas.

Neste projeto, serão utilizadas duas informações:

| Informação | Descrição |
|---|---|
| Placa | Identificação do veículo |
| Velocidade | Velocidade registrada em km/h |

Para fins de estudo, será considerado um limite
de velocidade de **80 km/h**.

| Velocidade registrada | Comportamento esperado |
|---|---|
| 60 km/h | Nenhum alerta |
| 80 km/h | Nenhum alerta |
| 100 km/h | Gerar alerta de excesso de velocidade |

A regra de negócio será processada pelo serviço
de alertas, mantendo o serviço de telemetria
responsável apenas pelo recebimento, validação
e publicação das informações.

## Arquitetura da solução

A arquitetura planejada será composta por dois
microsserviços independentes, que se comunicarão
de forma assíncrona utilizando Apache Kafka.

```mermaid
flowchart LR
    A["Veículo simulado"]
    B["Telemetry Service<br/>Java + Spring Boot"]
    C["Apache Kafka<br/>vehicle-telemetry"]
    D["Alert Service<br/>Kotlin + Spring Boot"]
    E[("PostgreSQL")]

    A -->|HTTP POST| B
    B -->|Publicação| C
    C -->|Consumo| D
    D -->|Persistência| E

    style A fill:#E0F2F1,stroke:#007D78,color:#173C50
    style B fill:#173C50,stroke:#007D78,color:#FFFFFF
    style C fill:#007D78,stroke:#173C50,color:#FFFFFF
    style D fill:#173C50,stroke:#007D78,color:#FFFFFF
    style E fill:#E0F2F1,stroke:#007D78,color:#173C50
```

### Telemetry Service

Microsserviço desenvolvido em Java e Spring Boot.

Responsabilidades:

- Receber informações através de uma API REST.
- Validar os dados recebidos.
- Publicar eventos no Apache Kafka.
- Disponibilizar informações sobre a saúde da aplicação.

### Alert Service

Microsserviço planejado para desenvolvimento em
Kotlin e Spring Boot.

Responsabilidades:

- Consumir eventos publicados no Kafka.
- Verificar a velocidade registrada.
- Aplicar a regra de negócio.
- Armazenar os alertas gerados.

### Apache Kafka

Responsável pela comunicação assíncrona entre
os microsserviços.
Permite que o serviço de telemetria publique eventos
sem depender da conclusão do processamento realizado
pelo serviço de alertas.

### PostgreSQL

Banco de dados relacional que será utilizado para
armazenar os alertas de excesso de velocidade.

> A arquitetura apresentada representa a evolução
> planejada do projeto.

## Tecnologias

| Tecnologia | Responsabilidade | Situação |
|---|---|---|
| Java 17 | Desenvolvimento backend | Configurado |
| Spring Boot 4.2.1 | Desenvolvimento dos serviços | Configurado |
| Spring Web | Construção da API REST | Dependência adicionada |
| Bean Validation | Validação dos dados | Dependência adicionada |
| Spring Boot Actuator | Monitoramento da aplicação | Disponível |
| Gradle | Build e gerenciamento de dependências | Configurado |
| Apache Kafka | Comunicação orientada a eventos | Planejado |
| Kotlin | Desenvolvimento do serviço de alertas | Planejado |
| PostgreSQL | Persistência de dados | Planejado |
| JUnit | Testes automatizados | Implementado |
| MockMvc | Testes da camada REST | Implementado |
| Mockito | Simulação de dependências nos testes | Planejado |
| Docker | Execução de containers | Ambiente configurado |
| Docker Compose | Gerenciamento de containers | Ambiente configurado |
| Git | Controle de versão | Configurado |
| GitHub Actions | Integração contínua | Planejado |
| AWS | Infraestrutura em nuvem | Estudo planejado |

## Estrutura do projeto

```text
telemetry-service/
│
├── gradle/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/denisecastro/telemetry/
│   │   │       └── TelemetryServiceApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.yaml
│   │
│   └── test/
│       └── java/
│           └── br/com/denisecastro/telemetry/
│               └── TelemetryServiceApplicationTests.java
│
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── .gitignore
└── README.md
```

A estrutura será ampliada conforme a necessidade,
respeitando a separação de responsabilidades
e evitando complexidade desnecessária.

## Como executar

### Pré-requisitos

| Ferramenta | Versão utilizada |
|---|---|
| Java | 17 |
| Docker | 29.1.3 |
| Docker Compose | 2.40.3 |
| IDE | IntelliJ IDEA |
| Git | Instalado |

Docker e Docker Compose serão necessários nas
etapas de integração com Kafka e PostgreSQL.

### Verificando o ambiente

```bash
java -version
```

```bash
docker --version
```

```bash
docker compose version
```

### Executando a aplicação

Na raiz do projeto, execute:

```bash
./gradlew bootRun
```

A aplicação estará disponível em:

```text
http://localhost:8080
```

Também é possível executar diretamente pelo
IntelliJ IDEA através da classe:

```java
TelemetryServiceApplication
```

### Verificando a saúde da aplicação

Acesse:

```http
GET http://localhost:8080/actuator/health
```

Ou execute no terminal:

```bash
curl http://localhost:8080/actuator/health
```

Resposta obtida:

```json
{
  "groups": [
    "liveness",
    "readiness"
  ],
  "status": "UP"
}
```

O status `UP` indica que a verificação de saúde
da aplicação foi bem-sucedida.

## Documentação da API

### Endpoints

| Método | Endpoint | Responsabilidade | Situação |
|---|---|---|---|
| GET | `/actuator/health` | Verificar a saúde da aplicação | Disponível |
| POST | `/telemetry` | Receber informações do veículo | Planejado |

### Recebimento de telemetria

Endpoint planejado:

```http
POST /telemetry
Content-Type: application/json
```

Exemplo de corpo da requisição:

```json
{
  "plate": "ABC1D23",
  "speed": 100
}
```

### Validação dos dados

As informações recebidas serão validadas antes
da publicação do evento.

Inicialmente, serão consideradas as seguintes regras:

- A placa deverá ser informada.
- A velocidade deverá ser informada.
- A velocidade não poderá ser negativa.

Caso os dados sejam inválidos, a API deverá
retornar o código HTTP `400 Bad Request`.

## Apache Kafka

![Kafka](https://img.shields.io/badge/Event--Driven_Architecture-173C50?style=for-the-badge&logo=apachekafka&logoColor=white)

O Apache Kafka é uma plataforma distribuída
utilizada para transmissão, armazenamento
e processamento de eventos.
Neste projeto, será utilizado para permitir
a comunicação assíncrona entre os microsserviços.

### Principais componentes

| Componente | Responsabilidade |
|---|---|
| Producer | Publica eventos no Kafka |
| Consumer | Consome eventos publicados |
| Topic | Canal lógico onde os eventos são armazenados |
| Broker | Servidor responsável por armazenar e disponibilizar eventos |
| Partition | Divisão de um tópico |
| Offset | Posição de um evento dentro de uma partição |
| Consumer Group | Grupo de consumidores que compartilha o processamento das partições |

### Fluxo de comunicação

```mermaid
sequenceDiagram
    participant V as Veículo
    participant T as Telemetry Service
    participant K as Apache Kafka
    participant A as Alert Service

    V->>T: Envia placa e velocidade
    T->>T: Valida os dados
    T->>K: Publica evento
    K-->>A: Evento disponível para consumo
    A->>A: Verifica limite de velocidade
```

### Tópico planejado

```text
vehicle-telemetry
```

### Comunicação síncrona e assíncrona

| Síncrona | Assíncrona |
|---|---|
| O solicitante aguarda uma resposta | O processamento pode acontecer posteriormente |
| Exemplo: requisição HTTP | Exemplo: publicação de evento no Kafka |
| Pode criar dependência temporal entre serviços | Reduz a dependência temporal entre serviços |

A comunicação assíncrona permite que os serviços
evoluam e processem informações de maneira
mais independente.

## Persistência de dados

![PostgreSQL](https://img.shields.io/badge/PostgreSQL-173C50?style=for-the-badge&logo=postgresql&logoColor=white)

O PostgreSQL será utilizado pelo serviço de alertas
para armazenar os registros de excesso de velocidade.

A persistência permitirá praticar:

- SQL.
- Bancos de dados relacionais.
- Criação de tabelas.
- Inserção e consulta de registros.
- Restrições de integridade.
- Prevenção de registros duplicados.

A estrutura do banco de dados será documentada
durante sua implementação.

## Testes e qualidade de código

Os testes serão desenvolvidos de forma incremental,
acompanhando a implementação das funcionalidades.

### Testes unitários

Verificam o comportamento de pequenas unidades
de código de forma isolada.
Neste projeto, utilizamos JUnit e Jakarta Bean Validation
para verificar as restrições definidas no DTO de telemetria,
sem inicializar o contexto do Spring Boot.
Foram utilizados testes parametrizados para reduzir
a duplicação de código e ampliar os cenários de validação.

| Cenário | Testes |
|---|---:|
| Telemetria válida | 1 |
| Placa inválida | 4 |
| Velocidade inválida | 4 |
| Veículo parado | 1 |
| **Total** | **10** |

### Testes de integração

Verificam se diferentes componentes funcionam
corretamente quando utilizados em conjunto.
Utilizamos SpringBootTest para verificar a inicialização
do contexto da aplicação e MockMvc com WebMvcTest
para testar especificamente a camada REST.
Os testes com MockMvc simulam requisições HTTP
sem precisar iniciar um servidor HTTP real.

| Cenário | Testes |
|---|---:|
| Inicialização do contexto Spring Boot | 1 |
| Telemetria válida | 1 |
| Telemetria inválida | 5 |
| Veículo parado | 1 |
| JSON malformado | 1 |
| **Total** | **9** |

### TDD — Test Driven Development

Desenvolvimento orientado por testes.

```mermaid
flowchart LR
    A["RED<br/>Criar teste que falha"]
    B["GREEN<br/>Implementar a solução"]
    C["REFACTOR<br/>Melhorar o código"]

    A --> B
    B --> C
    C --> A

    style A fill:#FCE9E7,stroke:#C62828,color:#A83B3B
    style B fill:#E3F3EC,stroke:#2E7D32,color:#00695C
    style C fill:#E3F2FD,stroke:#1565C0,color:#173C50
```

### Executando os testes

```bash
./gradlew test
```

## Testes funcionais com Postman

O projeto disponibiliza uma Collection do Postman com testes
automatizados para verificar a disponibilidade da aplicação,
o recebimento de eventos de telemetria e a validação dos
dados enviados à API.

### Cenários de teste

| Cenário | Método | HTTP esperado | Testes |
|---|---|---|---:|
| Disponibilidade da aplicação | GET | 200 OK | 3 |
| Telemetria válida | POST | 200 OK | 2 |
| Placa inválida | POST | 400 Bad Request | 1 |
| Velocidade negativa | POST | 400 Bad Request | 1 |
| Velocidade não informada | POST | 400 Bad Request | 1 |
| Veículo parado | POST | 200 OK | 2 |
| **Total** | | | **10** |

### Como executar os testes

1. Inicie a aplicação:

   ```bash
   ./gradlew bootRun
   ```

2. Abra o Postman.
3. Importe os arquivos disponíveis no diretório `postman`:
   - `telemetry-api.postman_collection.json`
   - `local.postman_environment.json`
4. Selecione o ambiente `Local`.
5. Abra a Collection `Telemetry API`.
6. Clique em `Run`.
7. Selecione todas as requisições e execute os testes.

### Resultado obtido

- Requisições executadas: 6
- Testes aprovados: 10
- Testes reprovados: 0
- Taxa de aprovação: 100%

Os testes verificam automaticamente os códigos de resposta HTTP,
a disponibilidade da aplicação e o comportamento da API diante
de dados válidos e inválidos.

### Boas práticas

| Princípio | Aplicação |
|---|---|
| SOLID | Organização do código e separação de responsabilidades |
| KISS | Manter as soluções simples |
| DRY | Evitar duplicação desnecessária de conhecimento e código |
| Clean Code | Escrever código claro e compreensível |
| Code Review | Revisar alterações para melhorar a qualidade do código |

## Observabilidade

Observabilidade é a capacidade de compreender
o comportamento de um sistema através das
informações produzidas durante sua execução.

### Principais pilares

| Pilar | Finalidade |
|---|---|
| Logs | Registrar acontecimentos e erros |
| Métricas | Acompanhar indicadores de funcionamento |
| Traces | Rastrear operações entre componentes e serviços |

### Spring Boot Actuator

Disponibiliza recursos para acompanhar a saúde
e o funcionamento da aplicação.

| Endpoint | Finalidade |
|---|---|
| `/actuator/health` | Verificar a saúde da aplicação |
| `/actuator/metrics` | Consultar métricas |
| `/actuator/info` | Consultar informações da aplicação |

Alguns endpoints precisam ser habilitados
explicitamente.

### Liveness e Readiness

**Liveness:** indica se a aplicação está viva
ou precisa ser reiniciada.

**Readiness:** indica se a aplicação está pronta
para receber requisições.

Esses indicadores são importantes para o
monitoramento de sistemas distribuídos.

### Troubleshooting

Processo de identificação, investigação
e resolução de problemas.
Neste projeto, serão utilizados logs e
indicadores de saúde para auxiliar na
identificação de possíveis falhas.

## Resiliência e idempotência

### Resiliência

Capacidade de um sistema lidar com falhas,
mantendo ou recuperando seu funcionamento.
Serão explorados conceitos como:

- Tratamento de exceções.
- Retry — novas tentativas de processamento.
- Registro de erros.
- Recuperação de falhas temporárias.

### Idempotência

Capacidade de repetir uma operação sem produzir
efeitos adicionais indesejados.
Por exemplo, caso um mesmo evento de excesso de
velocidade seja processado duas vezes, o sistema
deverá evitar a criação de alertas duplicados.
Esse comportamento será implementado nas
próximas etapas do projeto.

## CI/CD

![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-173C50?style=for-the-badge&logo=githubactions&logoColor=white)

### CI — Continuous Integration

Integração contínua de código, permitindo
executar builds e testes automaticamente
a cada alteração.

### CD — Continuous Delivery ou Deployment

Automação dos processos de preparação,
entrega ou implantação de novas versões
da aplicação.

### Pipeline planejado

```mermaid
flowchart LR
    A[Commit] --> B[GitHub]
    B --> C[GitHub Actions]
    C --> D[Build]
    D --> E[Testes]
    E --> F[Validação]

    style A fill:#173C50,color:#FFFFFF
    style B fill:#173C50,color:#FFFFFF
    style C fill:#007D78,color:#FFFFFF
    style D fill:#E0F2F1,color:#173C50
    style E fill:#E0F2F1,color:#173C50
    style F fill:#007D78,color:#FFFFFF
```

## AWS

Amazon Web Services é uma plataforma de
serviços de computação em nuvem.
Alguns serviços que poderiam ser utilizados
em uma evolução deste projeto:

| Serviço | Possível aplicação |
|---|---|
| Amazon EC2 | Executar aplicações em servidores virtuais |
| Amazon ECS | Gerenciar aplicações em containers |
| Amazon MSK | Executar Apache Kafka gerenciado |
| Amazon RDS | Utilizar PostgreSQL gerenciado |
| Amazon CloudWatch | Monitorar logs e métricas |
| Amazon IAM | Gerenciar identidades e permissões |

Inicialmente, esses serviços serão estudados
conceitualmente, sem necessidade de contratação
de infraestrutura em nuvem.

## Conceitos técnicos

### Backend

Camada responsável pelo processamento de
informações, aplicação de regras de negócio,
integração entre sistemas e acesso aos dados.

### Spring Boot

Facilita o desenvolvimento de aplicações
baseadas no framework Spring, oferecendo
configuração automática e servidor web integrado.

### API REST

Estilo arquitetural utilizado na comunicação
entre sistemas.
Neste projeto, a comunicação com a API
será realizada utilizando HTTP e JSON.

### Microsserviços

Arquitetura que divide um sistema em serviços
menores, com responsabilidades específicas
e possibilidade de implantação independente.

### Sistemas distribuídos

Sistemas compostos por componentes independentes
que se comunicam através de uma rede para
realizar determinadas operações.

### Event-Driven Architecture

Arquitetura orientada a eventos.
Permite que componentes publiquem informações
sobre acontecimentos e que outros componentes
processem essas informações.

### Injeção de dependências

Técnica na qual um componente recebe suas
dependências externamente, em vez de precisar
criá-las diretamente.
Facilita o desacoplamento, a manutenção
e a realização de testes.

### Docker

Ferramenta que permite executar aplicações
e suas dependências em ambientes isolados,
chamados containers.

### Docker Compose

Ferramenta que permite configurar e gerenciar
múltiplos containers através de um arquivo YAML.

### Gradle

Ferramenta de automação de build, utilizada
para gerenciar dependências, compilar código
e executar testes.

### Git

Sistema de controle de versão que permite
acompanhar alterações no código-fonte.

### Inteligência artificial generativa

Utilizada como ferramenta de apoio ao aprendizado,
à documentação, à revisão de código e à análise
de possíveis soluções.
As sugestões geradas devem ser compreendidas,
revisadas e validadas através de testes.

## Evolução do projeto

### Etapa 01 — Ambiente e configuração

- [x] Configuração do Java 17.
- [x] Configuração do IntelliJ IDEA.
- [x] Instalação do Docker.
- [x] Instalação do Docker Compose.
- [x] Criação do projeto Spring Boot.
- [x] Execução da aplicação.
- [x] Validação com Spring Boot Actuator.
- [x] Inicialização do Git.
- [x] Primeiro commit.

### Etapa 02 — API REST

- [x] Criação do endpoint de telemetria.
- [x] Validação dos dados recebidos.
- [ ] Tratamento personalizado de exceções.
- [x] Implementação de testes funcionais com Postman.
- [x] Implementação de testes de validação com JUnit.
- [x] Implementação de testes da API com MockMvc.

### Etapa 03 — Apache Kafka

- [ ] Configuração do Kafka com Docker Compose.
- [ ] Criação do tópico de telemetria.
- [ ] Implementação do Producer.
- [ ] Publicação de eventos.

### Etapa 04 — Serviço de alertas

- [ ] Criação do microsserviço com Kotlin.
- [ ] Implementação do Consumer.
- [ ] Implementação da regra de negócio.
- [ ] Testes automatizados.

### Etapa 05 — Persistência

- [ ] Configuração do PostgreSQL.
- [ ] Criação da estrutura do banco.
- [ ] Armazenamento dos alertas.
- [ ] Consultas SQL.

### Etapa 06 — Qualidade e observabilidade

- [ ] Implementação de logs.
- [ ] Configuração de métricas.
- [ ] Tratamento de falhas.
- [ ] Implementação de idempotência.
- [ ] Configuração do GitHub Actions.
- [ ] Estudo dos serviços AWS.

## Referências

Documentações oficiais utilizadas como
referência para o desenvolvimento:

- [Java](https://docs.oracle.com/en/java/)
- [Spring Boot](https://docs.spring.io/spring-boot/)
- [Spring for Apache Kafka](https://docs.spring.io/spring-kafka/reference/)
- [Apache Kafka](https://kafka.apache.org/documentation/)
- [Kotlin](https://kotlinlang.org/docs/home.html)
- [PostgreSQL](https://www.postgresql.org/docs/)
- [Docker](https://docs.docker.com/)
- [Gradle](https://docs.gradle.org/)
- [JUnit](https://junit.org/)
- [GitHub Actions](https://docs.github.com/actions)
- [AWS](https://docs.aws.amazon.com/)

---

## Autora

**Denise Castro**

Desenvolvedora de Software com experiência em
Java, Kotlin e desenvolvimento Android nativo,
ampliando meus conhecimentos em desenvolvimento
backend, microsserviços, sistemas distribuídos
e arquiteturas orientadas a eventos.

---

<div align="center">

**Telemetry Service**

Desenvolvimento incremental · Qualidade de código · Aprendizado contínuo

</div>
