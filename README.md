# Cosmetics Microservices

[![Build](https://github.com/Maria-Rek/cosmetics-microservices/actions/workflows/build.yml/badge.svg)](https://github.com/Maria-Rek/cosmetics-microservices/actions/workflows/build.yml)

A catalog of cosmetic brands and their products, built as a small microservice system with Spring Boot, Spring Cloud and Angular, and run entirely with Docker Compose.

The project grew step by step during the Internet Services Architectures course at Gdańsk University of Technology: from a plain Java SE program to services with discovery, load balancing, database migrations and centralized configuration. Every stage is kept as a git tag (see [Project history](#project-history)).

## Architecture

```mermaid
flowchart LR
    browser([Browser]) --> frontend["frontend<br/>Angular + NGINX :80"]
    frontend -- "/api" --> gateway["gateway<br/>Spring Cloud Gateway :8080"]
    gateway --> brand["brand-service"]
    gateway --> cosmetic1["cosmetic-service #1"]
    gateway --> cosmetic2["cosmetic-service #2"]
    brand -- "brand events" --> cosmetic1
    brand -- "brand events" --> cosmetic2
    brand --> brandDb[("brand-db<br/>PostgreSQL")]
    cosmetic1 --> cosmeticDb[("cosmetic-db<br/>PostgreSQL")]
    cosmetic2 --> cosmeticDb
    consul{{"Consul"}}
    config["config-server"]
```

- **frontend**: Angular application served by NGINX, which proxies `/api` requests to the gateway.
- **gateway**: Spring Cloud Gateway routing brand requests to `brand-service` and cosmetic requests to `cosmetic-service` through the load balancer (`lb://`).
- **brand-service**: manages brands. When a brand is created or deleted, it notifies `cosmetic-service` through a load-balanced `RestTemplate`.
- **cosmetic-service**: manages cosmetics and keeps a simplified copy of each brand. It runs in two instances that share one database, and every request is logged with the instance that handled it.
- **Consul**: service discovery for all Spring services.
- **config-server**: Spring Cloud Config server that provides database and discovery settings to the services.
- **PostgreSQL**: a separate database with a named volume for each service. Tables and sample data are created by Liquibase.

## Tech stack

| Area | Technologies |
|---|---|
| Backend | Java 25, Spring Boot 4.1, Spring Data JPA, Spring MVC, Lombok |
| Microservices | Spring Cloud Gateway, Spring Cloud Consul, Spring Cloud LoadBalancer, Spring Cloud Config |
| Database | PostgreSQL 18, Liquibase |
| Frontend | Angular 22, TypeScript |
| Infrastructure | Docker, Docker Compose, NGINX, Consul, GitHub Actions |

## Running locally

The only requirement is Docker: the services and the frontend are compiled inside the images.

1. Create the `.env` file with database credentials:
   ```bash
   cp .env.example .env
   ```
   and fill in `BRAND_DB_USER`, `BRAND_DB_PASSWORD`, `COSMETIC_DB_USER` and `COSMETIC_DB_PASSWORD`.
2. Build and start everything:
   ```bash
   docker compose up -d --build
   ```
   The first build takes a few minutes. After the containers start, give the services about a minute to register in Consul before opening the frontend.

| Address | What it is |
|---|---|
| http://localhost | Angular frontend |
| http://localhost:8080/api/brands | REST API through the gateway |
| http://localhost:8500 | Consul UI with the registered services |

Example requests for every endpoint are in [`request.http`](request.http).

## REST API

| Method | Path | Description |
|---|---|---|
| GET | `/api/brands` | List brands |
| GET, PUT, DELETE | `/api/brands/{id}` | Get, create or update, delete a brand (deleting removes its cosmetics) |
| GET | `/api/brands/{brandId}/cosmetics` | List cosmetics of a brand |
| PUT | `/api/brands/{brandId}/cosmetics/{cosmeticId}` | Create or update a cosmetic of a brand |
| GET | `/api/cosmetics` | List all cosmetics |
| GET, DELETE | `/api/cosmetics/{id}` | Get or delete a cosmetic |

## Project structure

```
brand-service/      brands, brand events, Liquibase changelogs
cosmetic-service/   cosmetics and simplified brands, Liquibase changelogs
gateway/            Spring Cloud Gateway routes
config-server/      Spring Cloud Config server and service configuration
frontend/           Angular application, NGINX configuration
docker-compose.yml  the whole system with Consul and PostgreSQL
request.http        example HTTP requests
```

## Project history

| Tag | Stage |
|---|---|
| [`lab-1`](../../tree/lab-1) | Java SE: entities, Stream API, serialization, parallel processing with `ForkJoinPool` |
| [`lab-2`](../../tree/lab-2) | Spring Boot with Spring Data JPA and an H2 database |
| [`lab-3`](../../tree/lab-3) | REST API with Spring MVC and DTOs |
| [`lab-4`](../../tree/lab-4) | Split into two services with REST events and Spring Cloud Gateway |
| [`lab-5`](../../tree/lab-5) | Angular frontend |
| [`lab-6`](../../tree/lab-6) | Docker images and Docker Compose with PostgreSQL |
| [`lab-7`](../../tree/lab-7) | Consul discovery, load balancing, Liquibase and Spring Cloud Config |
