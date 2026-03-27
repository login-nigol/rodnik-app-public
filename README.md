# Rodnik App

Microservice-based authentication system.

## Stack
- Spring Boot
- PostgreSQL
- Docker
- GitHub Actions (CI/CD)
- React (frontend)

## Architecture
Frontend → Auth Service → PostgreSQL

## Deployment
The application is deployed on a VPS using Docker.
CI/CD pipeline is implemented with GitHub Actions:
- run tests
- build
- deploy via SSH
- docker-compose up

## Services
- rodnik-auth-service – authentication microservice (JWT)
- rodnik-frontend – frontend application

## Run locally
```bash
docker-compose up --build