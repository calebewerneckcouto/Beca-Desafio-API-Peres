# API de Pedidos

API REST de pedidos feita com Java 21, Spring Boot, Maven, H2 e PostgreSQL.

## Como rodar
```bash
mvn spring-boot:run
```

Para trocar o banco, altere no `application.properties`:
```properties
spring.profiles.active=h2
# ou
spring.profiles.active=postgres
```

## Links
- Swagger: http://localhost:8080/swagger-ui.html
- Console H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:pedidosdb`)

## Endpoints
| Método | Rota          | Descrição        |
|--------|---------------|------------------|
| GET    | /pedidos      | Lista os pedidos |
| GET    | /pedidos/{id} | Busca por id     |
| POST   | /pedidos      | Cria um pedido   |
| PUT    | /pedidos/{id} | Atualiza         |
| DELETE | /pedidos/{id} | Exclui           |

## Erros
| Status | Quando acontece |
|--------|-----------------|
| 400 | Dados inválidos, JSON mal formatado ou id que não é número |
| 404 | Pedido ou rota não encontrados |
| 405 | Método HTTP não permitido |
| 500 | Erro inesperado |

## Testes e cobertura
```bash
mvn test          # roda os testes e gera o relatório
mvn clean verify  # falha se a cobertura for menor que 80%
```
Relatório de cobertura: `target/site/jacoco/index.html`