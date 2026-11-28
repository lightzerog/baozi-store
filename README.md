# Baozi Store — API REST

Projeto de referência para a atividade prática da disciplina **Desenvolvimento Web Back-End**, utilizando **Java 21**, **Spring Boot 3**, **Spring Data JPA**, **H2 / MySQL** e arquitetura **MVC**.

## Estrutura do Projeto

- `com.baozistore.model`: Entidades JPA (`Cliente`, `Produto`, `Pedido`)
- `com.baozistore.repository`: Interfaces `JpaRepository` (`ClienteRepository`, `ProdutoRepository`, `PedidoRepository`)
- `com.baozistore.controller`: Controladores REST (`ClienteController`, `ProdutoController`, `PedidoController`)

## Como Executar

### 1. Com H2 em memória (padrão)
Basta rodar via Maven:
```bash
mvn spring-boot:run
```
A API ficará disponível em `http://localhost:8080` e o console H2 em `http://localhost:8080/h2-console`.

### 2. Com MySQL
Em `src/main/resources/application.properties`, comente as propriedades do H2, descomente o bloco do MySQL e informe seu usuário/senha.

## Endpoints

| Recurso | Método | Rota | Descrição |
|---|---|---|---|
| Clientes | `POST` | `/clientes` | Cadastra cliente |
| Clientes | `GET` | `/clientes` | Lista todos os clientes |
| Clientes | `GET` | `/clientes/{id}` | Consulta cliente por ID |
| Clientes | `PUT` | `/clientes/{id}` | Atualiza cliente |
| Clientes | `DELETE` | `/clientes/{id}` | Remove cliente |
| Produtos | `POST` | `/produtos` | Cadastra produto |
| Produtos | `GET` | `/produtos` | Lista todos os produtos |
| Produtos | `GET` | `/produtos/{id}` | Consulta produto por ID |
| Produtos | `PUT` | `/produtos/{id}` | Atualiza produto |
| Produtos | `DELETE` | `/produtos/{id}` | Remove produto |
| Pedidos | `POST` | `/pedidos` | Registra pedido (valida clienteId e produtoId) |
| Pedidos | `GET` | `/pedidos` | Lista todos os pedidos |
| Pedidos | `GET` | `/pedidos/{id}` | Consulta pedido por ID |
| Pedidos | `PUT` | `/pedidos/{id}` | Atualiza pedido |
| Pedidos | `DELETE` | `/pedidos/{id}` | Remove pedido |

## Testes

- Testes automatizados: `mvn test`
- Postman: importe o arquivo `baozi-store.postman_collection.json` no Postman.
