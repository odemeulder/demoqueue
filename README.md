# demoqueue

A Spring Boot demo app showing how to use [`psqlqueue`](https://github.com/odemeulder/psqlqueue) — a PostgreSQL-backed task queue library — within a web service.

## Stack

- Java 21
- Spring Boot 4.0.6
- PostgreSQL (via Flyway migrations)
- [`us.demeulder:psqlqueue`](https://github.com/odemeulder/psqlqueue) (local Maven dependency)

## Prerequisites

1. **psqlqueue** — build and publish it to your local Maven repo first:
   ```bash
   cd ../psqlqueue
   ./gradlew publishToMavenLocal
   ```

2. **PostgreSQL** running at `localhost:5432/olivier` with schema `queue` and a user `db_user_app`.

## Commands

```bash
# Build
./gradlew build

# Run
./gradlew bootRun

# Test
./gradlew test
```

## Request Flow

`POST /placeOrder` triggers the following chain:

```
OrderController
  └── OrderService.processOrder()
        └── publishes "order.process" event
              └── OrderPlacedHandler.handle()
                    ├── publishes "send-email" event → SendEmailHandler
                    └── publishes "update-inventory" event → UpdateInventoryHandler
```

## Database

Flyway runs migrations from three locations on startup:

| Location | Source |
|---|---|
| `classpath:db/migration/app` | This app |
| `classpath:db/migration/psqlqueue` | Bundled in the psqlqueue jar |
| `classpath:db/migration` | Shared/override migrations |
