# Storefront Microservice (Spring Boot + RabbitMQ)

Projeto exemplo de microsserviço para controle de produtos de um e-commerce.
Tecnologias:
- Java 17, Spring Boot
- Spring Data JPA (H2 em memória)
- Spring AMQP / RabbitMQ
- OpenAPI (springdoc) para documentação

Como executar:
1. Subir RabbitMQ (docker-compose):
   `docker-compose up -d`
2. Construir e executar:
   `mvn clean package && java -jar target/storefront-0.0.1-SNAPSHOT.jar`

Endpoints:
- GET  /api/products
- GET  /api/products/{id}
- POST /api/products
- PUT  /api/products/{id}
- DELETE /api/products/{id}

Exemplo de mensagem RabbitMQ (JSON) para alterar disponibilidade:
```json
{
  "id": 1,
  "active": false
}
```

Obs: projeto preparado para uso local com H2. Ajuste `application.yml` para conectar a um banco real se necessário.
