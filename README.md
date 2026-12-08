# API Amarelinha — Sistema de Estoque

API REST desenvolvida em Java com Spring Boot para controle de estoque, produtos, categorias, unidades de medida e movimentações (entradas e saídas), criada como projeto final da disciplina de **Programação Orientada a Objetos (POO)**.

---

## Tecnologias Utilizadas

* **Linguagem & Framework:** Java 21, Spring Boot 4.2.0
* **Persistência & Migrations:** Spring Data JPA, MySQL 8.0, Flyway
* **Documentação:** Springdoc OpenAPI (Swagger UI)
* **Infraestrutura:** Docker & Docker Compose (build multi-stage com Maven)

---

## Pré-requisitos

Para rodar a aplicação via Docker, você **não** precisa instalar Java, Maven ou MySQL na sua máquina. Basta ter instalados:

* [Docker](https://www.docker.com/)
* Docker Compose (já incluso no Docker Desktop ou via plugin `docker-compose-plugin` no Linux)

---

## Como Rodar com Docker

1. **Clone o repositório e entre na pasta raiz do projeto** (onde está localizado o arquivo `docker-compose.yml`):
   ```bash
   git clone <URL_DO_REPOSITORIO>
   cd amaralinho
   ```

2. **Certifique-se de que a porta `8080` esteja livre** (feche qualquer instância rodando pelo IntelliJ ou outro servidor local).

3. **Construa a imagem e suba os containers (API + MySQL):**
   ```bash
   docker compose up --build -d
   ```

4. **Aguarde a inicialização:**
   O container da API aguarda automaticamente o MySQL ficar pronto (`healthy`) antes de executar as migrations do Flyway e iniciar o servidor. Para acompanhar os logs e confirmar que subiu:
   ```bash
   docker compose logs -f api
   ```
   Quando aparecer a mensagem `Started AmaralinhoApiApplication in ... seconds`, a API estará pronta para uso (pressione `Ctrl + C` para sair dos logs).

---

## Documentação Interativa (Swagger)

Com os containers em execução, acesse no navegador para visualizar os schemas e testar as rotas diretamente:

* **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
* **Especificação OpenAPI (JSON):** `http://localhost:8080/v3/api-docs`

---

## Integração com o Front-end (PHP / React) e CORS

A API já está configurada com **CORS liberado globalmente** (`allowedOriginPatterns("*")`) para os métodos `GET`, `POST`, `PUT`, `DELETE`, `PATCH` e `OPTIONS`, evitando bloqueios no navegador independentemente da porta utilizada pelo front-end.

### Qual URL base configurar no Front-end?

* **Front-end rodando direto na máquina** (XAMPP, Laragon, `php -S localhost:8000`, React/Vite `localhost:5173`) ou requisições feitas pelo navegador (`fetch` / `axios`):
  ```text
  http://localhost:8080
  ```
* **Front-end PHP rodando dentro de outro container Docker** (chamadas server-side via `cURL` ou `Guzzle`):
  ```text
  [http://host.docker.internal:8080](http://host.docker.internal:8080)
  ```
  *(Dentro de um container Docker, `localhost` aponta para o próprio container do PHP e não para a API).*

---

## Principais Endpoints

| Recurso | Métodos | Rotas | Descrição |
| :--- | :--- | :--- | :--- |
| **Dashboard** | `GET` | `/dashboard` | Resumo geral, alertas de estoque/validade e movimentações dos últimos 7 dias |
| **Produtos** | `GET`, `POST`, `PUT`, `DELETE` | `/produtos`, `/produtos/{id}` | Cadastro, consulta, edição e remoção de produtos |
| **Movimentações** | `GET`, `POST`, `DELETE` | `/movimentacoes`, `/movimentacoes/{id}` | Registro e listagem de entradas e saídas de estoque |
| **Histórico por Produto** | `GET` | `/movimentacoes/produto/{idProduto}` | Lista todas as movimentações de um produto específico |
| **Categorias** | `GET`, `POST`, `PUT`, `DELETE` | `/categorias`, `/categorias/{id}` | Gerenciamento de categorias de produtos |
| **Unidades de Medida** | `GET`, `POST`, `PUT`, `DELETE` | `/unidades-medida`, `/unidades-medida/{id}` | Gerenciamento de unidades (ex.: UN, KG, CX) |
| **Usuários** | `GET`, `POST`, `PUT`, `DELETE` | `/usuarios`, `/usuarios/{id}` | Cadastro de operadores responsáveis pelas movimentações |

> **Observação:** Como o foco do projeto é acadêmico (disciplina de POO), os endpoints são abertos e não exigem token de autenticação (JWT). Para registrar uma movimentação (`POST /movimentacoes`), basta enviar um `idUsuario` previamente cadastrado em `/usuarios`.

---

## Comandos Úteis do Docker

* **Verificar status dos containers:**
  ```bash
  docker compose ps
  ```
* **Parar os containers (mantendo os dados salvos no banco):**
  ```bash
  docker compose down
  ```
* **Resetar o banco de dados completamente (apaga o volume e recria as tabelas do zero):**
  ```bash
  docker compose down -v && docker compose up --build -d
  ```
* **Acessar o MySQL externo ao Docker (DBeaver / MySQL Workbench):**
  * **Host:** `localhost` | **Porta:** `3307` | **Banco:** `amarelinha_estoque` | **Usuário:** `root` | **Senha:** `root`

---

## Solução de Problemas Comuns

* **Erro `Bind for 0.0.0.0:8080 failed: port is already allocated`:** Já existe outro processo usando a porta `8080` na sua máquina. Encerre a aplicação no IntelliJ ou outro serviço nessa porta antes de rodar o `docker compose up`.
* **Erro de checksum ou falha do Flyway ao subir:** Caso alguma migration SQL tenha sido editada após o banco já ter sido criado, execute `docker compose down -v` para limpar o volume antigo e suba novamente.



* .read-me feito por IA.
