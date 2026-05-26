# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./gradlew build

# Run
./gradlew bootRun

# Test
./gradlew test

# Run a single test class
./gradlew test --tests "us.demeulder.demoqueue.DemoqueueApplicationTests"
```

## Architecture

This is a Spring Boot 4.0.6 / Java 21 demo app that illustrates using `us.demeulder:psqlqueue` — a local PostgreSQL-backed task queue library — within a web service.

**Key dependency**: `psqlqueue` is resolved from `mavenLocal()`. If it's missing, build and `./gradlew publishToMavenLocal` in that sibling project first.

**Request flow**: `POST /placeOrder` → `OrderController` → `OrderService.processOrder()`. `OrderController` also has `TaskQueueService` (from psqlqueue) injected, intended for enqueuing work asynchronously.

**Database**: PostgreSQL at `localhost:5432/olivier`, schema `queue`. Credentials are in `application.properties` (dev only). Flyway runs migrations from three classpaths: `db/migration/app`, `db/migration/psqlqueue` (bundled in the library jar), and `db/migration`.
