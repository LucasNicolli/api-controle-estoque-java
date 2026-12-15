# API de Controle de Estoque

API REST para controle de estoque desenvolvida com **Java 17, Spring Boot e PostgreSQL**.

O projeto permite cadastrar produtos, controlar entradas e saídas, consultar o histórico de movimentações e identificar itens com estoque baixo.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de produtos;
- Busca de produtos pelo nome;
- Registro de entradas e saídas de estoque;
- Bloqueio de saída maior que a quantidade disponível;
- Histórico de movimentações por produto;
- Consulta de produtos com estoque baixo;
- Validação dos dados de entrada;
- Tratamento padronizado de erros.

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- Maven
- Docker Compose
- JUnit 5 e Mockito

## Como executar

Suba o banco de dados:

```bash
docker compose up -d
```

Execute a aplicação com o Maven:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/produtos` | Cadastra um produto |
| GET | `/api/produtos` | Lista produtos, com busca opcional por `?nome=` |
| GET | `/api/produtos/{id}` | Busca um produto pelo ID |
| GET | `/api/produtos/estoque-baixo` | Lista produtos com estoque baixo |
| PUT | `/api/produtos/{id}` | Atualiza um produto |
| DELETE | `/api/produtos/{id}` | Exclui um produto |
| POST | `/api/produtos/{id}/movimentacoes` | Registra entrada ou saída |
| GET | `/api/produtos/{id}/movimentacoes` | Lista movimentações do produto |

## Exemplo de cadastro

```http
POST /api/produtos
Content-Type: application/json

{
  "codigo": "P001",
  "nome": "Teclado mecânico",
  "categoria": "Informática",
  "preco": 299.90,
  "quantidadeEstoque": 20,
  "estoqueMinimo": 5
}
```

## Exemplo de movimentação

```http
POST /api/produtos/1/movimentacoes
Content-Type: application/json

{
  "tipo": "SAIDA",
  "quantidade": 2,
  "motivo": "Venda"
}
```

## Testes

```bash
mvn test
```

## Autor

Lucas Nicoli dos Santos — desenvolvedor Java e engenheiro eletricista e de controle e automação.
