# InvestGestor

Multi-user investment portfolio management and financial analysis platform built with Java 25, Spring Boot, and PostgreSQL.

## Getting started

Requirements: Java 25, Docker with Compose, and Git.

1. Copy .env.example to .env and set a local database password.
2. Start PostgreSQL: docker compose up -d postgres
3. Start the application: ./mvnw spring-boot:run (Windows: mvnw.cmd spring-boot:run)
4. Open http://localhost:8080

The local database is for development only. Never reuse sample values outside a local environment. Flyway owns the schema; Hibernate validates it.

## Project structure

The application is a layered MVC monolith organized by feature. Private financial records must always be scoped to the authenticated owner. Financial values use decimal database types and explicit calculation rules.

## Current foundation

- Web MVC, Thymeleaf, Spring Security sessions
- PostgreSQL and versioned Flyway migrations
- Registration and authenticated dashboard foundation
- CI build and automated test pipeline

The Discovery requirements and evidence are in docs/. This project does not execute trades or hold customer funds.
