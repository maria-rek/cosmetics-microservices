# Cosmetics Microservices

[![Build](https://github.com/Maria-Rek/cosmetics-microservices/actions/workflows/build.yml/badge.svg)](https://github.com/Maria-Rek/cosmetics-microservices/actions/workflows/build.yml)

A catalog of cosmetic brands and their products, split into microservices with an Angular frontend.

I built it step by step during the Internet Services Architectures course at Gdańsk University of Technology, starting from a plain Java SE program. Each stage is kept as a git tag, listed in [Project history](#project-history).

Built with Java 25, Spring Boot 4, Spring Cloud (Gateway, Consul, LoadBalancer, Config), Spring Data JPA, Liquibase, PostgreSQL, Angular 22, Docker Compose and GitHub Actions.

![Brand details page with the brand's cosmetics](docs/screenshot.png)

## Architecture

```mermaid
flowchart LR
    browser([Browser]) --> frontend["frontend<br/>Angular + NGINX :80"]
    frontend -- "/api" --> gateway["gateway<br/>Spring Cloud Gateway :8080"]
    gateway --> brand["brand-service"]
    gateway -- "load balanced" --> cosmetics
    brand -- "brand events,<br/>load balanced" --> cosmetics
    subgraph cosmetics["cosmetic-service"]
        cosmetic1["instance 1"]
        cosmetic2["instance 2"]
    end
    brand --> brandDb[("brand-db<br/>PostgreSQL")]
    cosmetics --> cosmeticDb[("cosmetic-db<br/>PostgreSQL")]
    subgraph platform["discovery and configuration"]
        consul{{"Consul"}}
        config["config-server"]
    end
    gateway & brand & cosmetics -.-> platform
```

NGINX serves the Angular app and forwards `/api` calls to the gateway. The gateway uses the load balancer to send them to `brand-service` or to one of the two `cosmetic-service` instances, which share one database.

When a brand is created, updated or deleted, `brand-service` tells `cosmetic-service` about it over REST, so the cosmetics side keeps its own simplified copy of the brands. Every service registers in Consul and reads its settings, such as the database address, from the config server.

If `cosmetic-service` is down, the brand request fails with 503 and nothing changes. The two services do not share a transaction, though, so if `brand-service` fails to save after `cosmetic-service` has already been notified, the two copies can get out of sync. An outbox table or a message broker would solve that.

## Running locally

You only need Docker. The services and the frontend are compiled inside the images.

```bash
cp .env.example .env
```

Fill in the database users and passwords in `.env`, then:

```bash
docker compose up -d --build
```

The first build takes a few minutes, and after the containers start the services need about a minute to register in Consul. Then open http://localhost for the app and http://localhost:8500 for the Consul UI. The API is also available directly at http://localhost:8080/api/brands, and [`request.http`](request.http) has example requests for every endpoint.

The backend tests run with `mvn verify` (JDK 25) and the frontend tests with `npm test` in `frontend/`.

## REST API

| Method | Path | Description |
|---|---|---|
| GET | `/api/brands` | List brands |
| GET, PUT, DELETE | `/api/brands/{id}` | Get, create or update, delete a brand (deleting removes its cosmetics) |
| GET | `/api/brands/{brandId}/cosmetics` | List cosmetics of a brand |
| PUT | `/api/brands/{brandId}/cosmetics/{cosmeticId}` | Create or update a cosmetic of a brand |
| GET | `/api/cosmetics` | List all cosmetics |
| GET, DELETE | `/api/cosmetics/{id}` | Get or delete a cosmetic |

## Things I ran into

1. Two `cosmetic-service` instances starting at the same moment on an empty database both tried to create the Liquibase tables, and one of them crashed. It happened only in some starts, so one successful test was not enough to see it. Now the second instance waits until the first one is healthy, and the migrations always run once.
2. Containers sometimes ran old code. The Dockerfiles used to copy jars from `target/`, so after switching branches it was easy to start the previous version. Each Dockerfile now builds the code itself.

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
