# ecommerce-backend

Backend Spring Boot para la tienda e-commerce con autenticación JWT, gestión de productos, carrito, checkout y pedidos.

## Requisitos

- Java 17+
- Maven 3.9+
- PostgreSQL 16 (o Docker Compose)

## Variables de entorno

| Variable | Descripción | Valor por defecto |
|---|---|---|
| SPRING_DATASOURCE_URL | URL de PostgreSQL | jdbc:postgresql://localhost:5432/ecommercedb |
| SPRING_DATASOURCE_USERNAME | Usuario de la base de datos | ecommerceuser |
| SPRING_DATASOURCE_PASSWORD | Contraseña de la base de datos | ecommercepass |
| SPRING_JPA_HIBERNATE_DDL_AUTO | Estrategia de Hibernate | update |
| SERVER_PORT | Puerto de la API | 8080 |
| JWT_SECRET | Clave para firmar JWT | ecommerceSecretKey2024SuperLongAndSecureKeyForJWTSigning |
| JWT_EXPIRATION | Expiración del JWT en ms | 86400000 |
| CORS_ALLOWED_ORIGINS | Orígenes permitidos para el frontend | http://localhost:5173,http://127.0.0.1:5173,http://localhost:3000 |

## Ejecución local

```bash
cd ecommerce-backend/ecommerce-backend
./mvnw spring-boot:run
```

La API queda disponible en http://localhost:8080.

## Ejecución con Docker Compose

Desde la raíz del proyecto:

```bash
docker compose up --build
```

## Pruebas

```bash
cd ecommerce-backend/ecommerce-backend
./mvnw test
```

## Endpoints principales

- POST /api/auth/register
- POST /api/auth/login
- GET /api/products
- GET /api/products/{id}
- POST /api/cart
- POST /api/checkout
- GET /api/orders
