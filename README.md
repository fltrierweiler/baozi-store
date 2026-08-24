# Baozi Store API

API REST para controle de clientes, produtos e pedidos da Baozi Store — uma pequena loja de pãozinho chinês.

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Data JPA
- MySQL 8
- Docker / Docker Compose

## Como executar

### Pré-requisitos

- [Docker](https://www.docker.com/) instalado e em execução

### Subir o ambiente completo (banco + API)

```bash
docker compose up --build
```

Isso irá:
1. Iniciar um container MySQL 8 com o banco `baozi_store`
2. Compilar a aplicação e iniciar o container da API

A API ficará disponível em: `http://localhost:8080`

### Parar e remover os containers

```bash
docker compose down
```

Para remover também os volumes (dados do banco):

```bash
docker compose down -v
```

---

## Endpoints

### Produtos

| Método | Rota            | Descrição              |
|--------|-----------------|------------------------|
| POST   | /produtos       | Cadastrar produto      |
| GET    | /produtos       | Listar todos           |
| GET    | /produtos/{id}  | Buscar por ID          |
| PUT    | /produtos/{id}  | Atualizar produto      |
| DELETE | /produtos/{id}  | Deletar produto        |

**Exemplo de body (POST/PUT):**
```json
{
  "nome": "Pãozinho Chinês",
  "preco": 2.50,
  "estoque": true
}
```

---

### Clientes

| Método | Rota            | Descrição              |
|--------|-----------------|------------------------|
| POST   | /clientes       | Cadastrar cliente      |
| GET    | /clientes       | Listar todos           |
| GET    | /clientes/{id}  | Buscar por ID          |
| PUT    | /clientes/{id}  | Atualizar cliente      |
| DELETE | /clientes/{id}  | Deletar cliente        |

**Exemplo de body (POST/PUT):**
```json
{
  "nome": "Fernando3811788",
  "clienteDesde": "1997-08-02"
}
```

---

### Pedidos

| Método | Rota           | Descrição              |
|--------|----------------|------------------------|
| POST   | /pedidos       | Registrar pedido       |
| GET    | /pedidos       | Listar todos           |
| GET    | /pedidos/{id}  | Buscar por ID          |
| PUT    | /pedidos/{id}  | Atualizar pedido       |
| DELETE | /pedidos/{id}  | Deletar pedido         |

**Exemplo de body (POST/PUT):**
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 500
}
```

**Exemplo de resposta:**
```json
{
  "id": 1,
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 500
}
```

---

## Executar localmente (sem Docker)

Caso prefira executar sem Docker, é necessário ter o MySQL rodando localmente com um banco chamado `baozi_store` e configurar as variáveis de ambiente:

```bash
DB_HOST=localhost
DB_PORT=3306
DB_NAME=baozi_store
DB_USER=root
DB_PASSWORD=root
```

Então execute:

```bash
./mvnw spring-boot:run
```
