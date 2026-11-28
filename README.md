# KartNest — Spring Boot Retail Shop

A complete educational retail storefront with product catalog, cart, checkout, order history, stock management, REST APIs, H2 persistence, tests, and Docker support.

## Requirements
- Java 21
- Maven 3.9+

## Run locally
```bash
mvn clean test
mvn spring-boot:run
```
Open **http://localhost:8080**. Sample products are seeded automatically on first startup.

## Build executable JAR
```bash
mvn clean package
java -jar target/retail-shop-1.0.0.jar
```

## Docker
```bash
mvn clean package
docker build -t kartnest-retail:1.0.0 .
docker run --rm -p 8080:8080 -v kartnest-data:/app/data kartnest-retail:1.0.0
```

## API endpoints
| Method | Path | Description |
|---|---|---|
| GET | `/api/products` | List products; optional `?search=` |
| GET | `/api/products/{id}` | Product details |
| POST | `/api/products` | Add product (demo-only; unauthenticated) |
| PUT | `/api/products/{id}/stock` | Set stock (demo-only; unauthenticated) |
| POST | `/api/orders` | Place order |
| GET | `/api/orders` | All orders (demo-only) |
| GET | `/api/orders/{id}` | Order details |
| GET | `/api/health` | Basic health response |
| GET | `/actuator/health` | Spring Boot Actuator health |

## Examples
```bash
curl http://localhost:8080/api/products
curl http://localhost:8080/actuator/health
curl -X POST http://localhost:8080/api/orders -H 'Content-Type: application/json' \
  -d '{"customerName":"Ananya","email":"ananya@example.com","address":"Bengaluru","items":[{"productId":1,"quantity":2}]}'
curl -X PUT http://localhost:8080/api/products/1/stock -H 'Content-Type: application/json' -d '{"stock":20}'
```

## Architecture
Browser (`index.html` + `app.js`) → REST controller → transactional service → Spring Data JPA → file-backed H2 database.

## Important scope limits
This is a **learning/demo** application, not a production payment platform. It intentionally has **no login or authorization**, so product mutation and order history endpoints are public. Do not expose it to the public internet or store real customer information. The file-backed H2 database is suitable for local demos; use PostgreSQL/MySQL and schema migrations for production. The shopping cart is kept in the browser's localStorage. The app does not process payments. For high-concurrency inventory, introduce database-level locking or atomic inventory updates, and for production deployment add authentication, authorization, observability, CSRF strategy, rate limits, secure secrets, and integration tests.
