# Palavras Service API

Microsserviço desenvolvido em **Java** e **Spring Boot** responsável por carregar uma base de palavras a partir de um arquivo texto na inicialização e fornecer palavras sorteadas aleatoriamente via API REST.

## Arquitetura e Decisões Técnicas

* **Carregamento em Memória (`@PostConstruct`):** A leitura do arquivo ocorre uma única vez na subida da aplicação, eliminando operações de disco (I/O) durante as requisições e garantindo respostas de baixíssima latência.
* **Concorrência Segura:** Utiliza `ThreadLocalRandom` para sorteios livres de contenção entre *threads*.
* **Suporte a Codificação Legada:** O charset de origem do arquivo (ex: `ISO-8859-1`) é configurável via `application.properties`, convertendo os dados corretamente para entrega padronizada em `UTF-8`.
* **Tratamento Global de Erros (RFC 9457):** Uso de `@RestControllerAdvice` com `ProblemDetail` para respostas de erro estruturadas em JSON (HTTP `404`, `503` e `500`), eliminando páginas HTML padrão.
* **Observabilidade Customizada:** Integração com Spring Boot Actuator incluindo um `HealthIndicator` dedicado (`palavras`) que sinaliza `DOWN` caso a base de palavras esteja vazia.

## Tecnologias Utilizadas

* Java / Spring Boot (Spring Web)
* Springdoc OpenAPI (Swagger UI)
* Spring Boot Actuator
* JUnit 5 & Mockito
* Maven & Docker

## Configuração (`application.properties`)

As principais propriedades configuráveis da aplicação são:

| Propriedade | Descrição | Valor Padrão |
| :--- | :--- | :--- |
| `server.port` | Porta HTTP em que o microsserviço sobe | `8081` |
| `app.palavras.arquivo` | Nome do arquivo texto dentro de `src/main/resources` | `palavras.txt` |
| `app.palavras.encoding` | Codificação utilizada para ler o arquivo texto | `ISO-8859-1` |

## Como Executar

### Pré-requisitos
* JDK 25+ e Maven 3.9+ (ou Docker)

### Rodando localmente com Maven
```bash
./mvnw spring-boot:run
```

### Rodando com Docker
```bash
docker build -t palavras-service:1.0.0 .
docker run -p 8081:8081 palavras-service:1.0.0
```

### Rodando os testes unitários e web
```bash
./mvnw test
```

## Endpoints Principais

* **Sortear palavra aleatória:** `GET http://localhost:8081/api/v1/palavras/aleatoria`
  ```json
  {
    "palavra": "algoritmo"
  }
  ```
* **Documentação Interativa (Swagger UI):** `http://localhost:8081/swagger-ui/index.html`
* **Saúde da Aplicação (Actuator):** `http://localhost:8081/actuator/health`
* **Informações do Serviço:** `http://localhost:8081/actuator/info`
