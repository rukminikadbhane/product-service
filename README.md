# Product Service

REST microservice for managing the product catalog of an e-commerce platform.
Part of a Spring Boot microservices project (API Gateway + Eureka service discovery).

## Tech stack
Java 21, Spring Boot 4, Spring Data JPA (Hibernate), PostgreSQL, Spring Cloud Netflix Eureka Client,
Bean Validation, springdoc-openapi (Swagger UI), JUnit 5, Mockito, Maven

## Features
- CRUD APIs for products
- Pagination, sorting and filtering by name and category
- Request validation with clear error responses (RFC 7807 ProblemDetail)
- DTO records to keep the API separate from the entity
- Registers itself with Eureka for service discovery
- Seed data (12 products) on first start
- Unit tests for the service layer (Mockito)

## API (through the gateway on port 8080)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/products | List products (page, size, sort, name, category) |
| GET | /api/products/{id} | Get one product |
| POST | /api/products | Create a product (201 + Location header) |
| PUT | /api/products/{id} | Update a product |
| DELETE | /api/products/{id} | Delete a product (204) |

Examples:
- `/api/products?page=0&size=5&sort=price,desc`
- `/api/products?category=Audio`
- `/api/products?name=sam&category=Mobiles`

Swagger UI (direct): http://localhost:8082/swagger-ui.html

## Run locally
1. Install JDK 21, Maven and PostgreSQL. Create a database named `product_db`.
2.Set the database password as an environment variable (never in the code):
   DB_PASSWORD=your_password
3. Start the services in this order:
   1. discovery-server (port 8761)
   2. product-service (port 8082)
   3. api-gateway (port 8080)
4. Open http://localhost:8080/api/products

## Run tests
```
mvnw.cmd test
```

## Roadmap
auth-service with JWT, order-service (Feign), Kafka events, Docker, CI.

## Caching (Redis)
Redis is required. Start it with Docker the first time:

    docker run -d --name redis -p 6379:6379 redis:7

Next time, just run `docker start redis`.

GET /api/products/{id} is cached in Redis (cache name "products", 5 minute expiry).
The entry is removed when the product is updated, deleted, or its stock changes.
Stock reduction always reads the database row with a lock, never the cache.