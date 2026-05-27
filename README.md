# API REST de Produtos

API REST desenvolvida em Java com Spring Boot para cadastro, consulta, atualizacao e exclusao de produtos. O projeto utiliza Spring Web MVC, Spring Data JPA, PostgreSQL, Lombok, Gradle e documentacao interativa com Swagger/OpenAPI.

## Sumario

- [Sobre o projeto](#sobre-o-projeto)
- [Tecnologias](#tecnologias)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Requisitos](#requisitos)
- [Configuracao do banco de dados](#configuracao-do-banco-de-dados)
- [Como executar](#como-executar)
- [Documentacao Swagger](#documentacao-swagger)
- [Modelo de dados](#modelo-de-dados)
- [Endpoints da API](#endpoints-da-api)
- [Exemplos de requisicoes](#exemplos-de-requisicoes)
- [Testes](#testes)
- [Configuracoes importantes](#configuracoes-importantes)
- [Observacoes](#observacoes)

## Sobre o projeto

Este projeto expoe uma API para gerenciamento de produtos. A entidade principal e `Produto`, persistida em uma tabela chamada `TB_PRODUTO`.

Funcionalidades disponiveis:

- Listar todos os produtos cadastrados.
- Buscar um produto pelo ID.
- Cadastrar um novo produto.
- Atualizar um produto existente.
- Deletar um produto pelo ID.

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Gradle Kotlin DSL
- Lombok
- Springdoc OpenAPI / Swagger UI
- Docker Compose
- JUnit 5

## Estrutura do projeto

```text
.
└── apirest
    ├── build.gradle.kts
    ├── docker-compose.yml
    ├── gradlew
    ├── gradlew.bat
    ├── settings.gradle.kts
    └── src
        ├── main
        │   ├── java
        │   │   └── com/produtos/apirest
        │   │       ├── ApirestApplication.java
        │   │       ├── config
        │   │       │   ├── CorsConfig.java
        │   │       │   └── SwaggerConfig.java
        │   │       ├── crontroller
        │   │       │   └── ProdutoController.java
        │   │       ├── model
        │   │       │   └── Produto.java
        │   │       └── repository
        │   │           └── ProdutoRepository.java
        │   └── resources
        │       └── application.yaml
        └── test
            └── java/com/produtos/apirest
                └── ApirestApplicationTests.java
```

## Requisitos

Antes de executar o projeto, tenha instalado:

- JDK 21 ou superior.
- Docker e Docker Compose, caso queira subir o PostgreSQL via container.
- Git, opcional para clonar o repositorio.

Nao e necessario instalar Gradle manualmente, pois o projeto possui Gradle Wrapper (`gradlew` e `gradlew.bat`).

## Configuracao do banco de dados

A API esta configurada para usar PostgreSQL.

Configuracao atual em `apirest/src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/produto
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver
```

O arquivo `apirest/docker-compose.yml` sobe um container PostgreSQL com:

```yaml
POSTGRES_DB: apirest
POSTGRES_USER: postgres
POSTGRES_PASSWORD: postgres
```

Para executar sem ajustes, o nome do banco no `application.yaml` e no `docker-compose.yml` precisa ser o mesmo. Existem duas opcoes:

1. Alterar `POSTGRES_DB` no `docker-compose.yml` para `produto`.
2. Alterar a URL do datasource no `application.yaml` para `jdbc:postgresql://localhost:5432/apirest`.

## Como executar

Entre na pasta da aplicacao:

```bash
cd apirest
```

Suba o banco PostgreSQL com Docker Compose:

```bash
docker compose up -d
```

Execute a aplicacao no Windows:

```bash
.\gradlew.bat bootRun
```

Execute a aplicacao no Linux/macOS:

```bash
./gradlew bootRun
```

Por padrao, a API ficara disponivel em:

```text
http://localhost:8080
```

Para parar o banco de dados:

```bash
docker compose down
```

Para parar o banco e remover o volume com os dados:

```bash
docker compose down -v
```

## Documentacao Swagger

O projeto usa Springdoc OpenAPI para gerar a documentacao da API.

Com a aplicacao em execucao, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

O JSON da especificacao OpenAPI fica disponivel em:

```text
http://localhost:8080/v3/api-docs
```

Informacoes configuradas no Swagger:

- Titulo: `Rest API 2026`
- Versao: `1.0`
- Descricao: `Documentacao Ofical API`

## Modelo de dados

### Produto

Classe: `com.produtos.apirest.model.Produto`

Tabela: `TB_PRODUTO`

| Campo | Tipo | Descricao |
| --- | --- | --- |
| `id` | `Long` | Identificador unico gerado automaticamente pelo banco. |
| `nome` | `String` | Nome do produto. |
| `quantidade` | `Integer` | Quantidade disponivel do produto. |
| `valor` | `Float` | Valor do produto. |

Exemplo em JSON:

```json
{
  "id": 1,
  "nome": "Notebook",
  "quantidade": 10,
  "valor": 3500.0
}
```

## Endpoints da API

Base path:

```text
/api
```

### Listar produtos

```http
GET /api/produtos
```

Retorna todos os produtos cadastrados.

Resposta esperada:

```json
[
  {
    "id": 1,
    "nome": "Notebook",
    "quantidade": 10,
    "valor": 3500.0
  }
]
```

### Buscar produto por ID

```http
GET /api/produto/{id}
```

Retorna um produto pelo identificador informado.

Exemplo:

```http
GET /api/produto/1
```

Resposta esperada:

```json
{
  "id": 1,
  "nome": "Notebook",
  "quantidade": 10,
  "valor": 3500.0
}
```

Observacao: caso o produto nao exista, a implementacao atual retorna `null`.

### Cadastrar produto

```http
POST /api/produto
```

Cadastra um novo produto. O campo `id` e definido como `null` antes de salvar, garantindo que o banco gere um novo identificador.

Corpo da requisicao:

```json
{
  "nome": "Mouse",
  "quantidade": 25,
  "valor": 89.9
}
```

Resposta esperada:

```json
{
  "id": 1,
  "nome": "Mouse",
  "quantidade": 25,
  "valor": 89.9
}
```

### Atualizar produto

```http
PUT /api/produto
```

Atualiza um produto. O corpo da requisicao deve conter o `id` do produto que sera atualizado.

Corpo da requisicao:

```json
{
  "id": 1,
  "nome": "Mouse Gamer",
  "quantidade": 15,
  "valor": 129.9
}
```

Resposta esperada:

```json
{
  "id": 1,
  "nome": "Mouse Gamer",
  "quantidade": 15,
  "valor": 129.9
}
```

Observacao: como o metodo usa `produtoRepository.save(produto)`, se o `id` informado nao existir, o JPA pode inserir um novo registro.

### Deletar produto

```http
DELETE /api/produto/{id}
```

Remove um produto pelo ID.

Exemplo:

```http
DELETE /api/produto/1
```

Resposta esperada:

```text
204/200 sem corpo de resposta, dependendo do comportamento do Spring para a chamada.
```

## Exemplos de requisicoes

### Cadastrar produto com cURL

```bash
curl -X POST http://localhost:8080/api/produto \
  -H "Content-Type: application/json" \
  -d '{"nome":"Teclado","quantidade":12,"valor":199.9}'
```

No PowerShell:

```powershell
Invoke-RestMethod `
  -Method Post `
  -Uri "http://localhost:8080/api/produto" `
  -ContentType "application/json" `
  -Body '{"nome":"Teclado","quantidade":12,"valor":199.9}'
```

### Listar produtos

```bash
curl http://localhost:8080/api/produtos
```

No PowerShell:

```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/produtos"
```

### Buscar produto por ID

```bash
curl http://localhost:8080/api/produto/1
```

No PowerShell:

```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/produto/1"
```

### Atualizar produto

```bash
curl -X PUT http://localhost:8080/api/produto \
  -H "Content-Type: application/json" \
  -d '{"id":1,"nome":"Teclado Mecanico","quantidade":8,"valor":249.9}'
```

No PowerShell:

```powershell
Invoke-RestMethod `
  -Method Put `
  -Uri "http://localhost:8080/api/produto" `
  -ContentType "application/json" `
  -Body '{"id":1,"nome":"Teclado Mecanico","quantidade":8,"valor":249.9}'
```

### Deletar produto

```bash
curl -X DELETE http://localhost:8080/api/produto/1
```

No PowerShell:

```powershell
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/api/produto/1"
```

## Testes

O projeto possui um teste de contexto da aplicacao:

```text
src/test/java/com/produtos/apirest/ApirestApplicationTests.java
```

Para executar os testes no Windows:

```bash
.\gradlew.bat test
```

Para executar os testes no Linux/macOS:

```bash
./gradlew test
```

## Configuracoes importantes

### JPA e Hibernate

No `application.yaml`, o Hibernate esta configurado com:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

Isso faz com que o Hibernate tente atualizar automaticamente o schema do banco conforme as entidades da aplicacao.

### Liquibase

O arquivo `application.yaml` habilita Liquibase:

```yaml
spring:
  liquibase:
    enabled: true
    change-log: classpath:db/changelog/db.changelog-master.yaml
```

Porem, na estrutura atual do projeto, nao existe o arquivo:

```text
src/main/resources/db/changelog/db.changelog-master.yaml
```

Se a aplicacao falhar ao iniciar por causa do Liquibase, existem duas alternativas:

1. Criar o changelog esperado em `src/main/resources/db/changelog/db.changelog-master.yaml`.
2. Desabilitar o Liquibase alterando `spring.liquibase.enabled` para `false`.

### CORS

A configuracao de CORS permite requisicoes originadas de:

```text
http://localhost:5173
```

Essa porta e comum em aplicacoes frontend executadas com Vite.

Arquivo responsavel:

```text
src/main/java/com/produtos/apirest/config/CorsConfig.java
```

### Swagger/OpenAPI

A configuracao customizada do OpenAPI esta em:

```text
src/main/java/com/produtos/apirest/config/SwaggerConfig.java
```

### Repository

O repositorio `ProdutoRepository` estende `JpaRepository<Produto, Long>`, fornecendo metodos prontos como:

- `findAll()`
- `findById(Long id)`
- `save(Produto produto)`
- `deleteById(Long id)`

## Observacoes

- O pacote do controller esta nomeado como `crontroller`. A aplicacao ainda consegue localizar o controller porque ele esta abaixo do pacote raiz `com.produtos.apirest`, mas o nome convencional seria `controller`.
- Algumas mensagens no codigo possuem acentuacao exibida de forma incorreta, como `nÃ£o` e `DocumentaÃ§Ã£o`. Isso indica possivel problema de encoding nos arquivos.
- O projeto usa `Float` para valores monetarios. Para sistemas financeiros ou de producao, `BigDecimal` costuma ser mais adequado.
- Os endpoints atuais nao retornam `ResponseEntity`, portanto nao ha tratamento explicito de status HTTP para cenarios como produto nao encontrado.
- O `POST /api/produto` ignora qualquer `id` enviado no corpo e sempre cria um novo registro.
- O `PUT /api/produto` depende do `id` no corpo da requisicao.

