# PetUniverse — Spring Cloud microservices

Platform for **owners**, **pets**, **veterinarians**, and **GenAI** assistants. Each business service owns its database; clients call the cluster through the **API Gateway**.

## Layout

```
pet-universe/
├── config-server/      # Spring Cloud Config (8888)
├── discovery-server/   # Eureka (8761)
├── api-gateway/        # Spring Cloud Gateway (8080)
├── admin-server/       # Spring Boot Admin (9090)
├── owner-service/      # Owners + owner/admin login (8081)
├── genai-service/      # Vector embeddings + query stubs (8082)
├── vets-service/       # Vets, owner↔vet links, services (8083)
└── pets-service/       # Pets per owner (8084)
```

## Domain (cross-service)

| Relationship | Where it lives |
|--------------|----------------|
| Owner → Pets (1:N) | `ownerId` on `pets-service` |
| Owner ↔ Vet (M:N) | `owner_vet_links` in `vets-service` |
| Vet → Owners → Pets | `GET /api/vets/{id}/care-overview` (calls `pets-service`) |

Logins (demo only — plaintext passwords; replace with Spring Security + JWT):

| Role | Endpoint |
|------|-----------|
| Owner | `POST /api/auth/owners/login` |
| Admin | `POST /api/auth/admin/login` |
| Vet | `POST /api/auth/vets/login` |

Demo users are seeded on startup (see `DataLoader` in each service).

## Spring Cloud Config

Central YAML lives in **`config/`** at the repo root. The **config-server** (port **8888**) serves it to every service using profile **`dev`** by default.

See **[config/CONFIG_SERVER.md](config/CONFIG_SERVER.md)** for native vs Git backend, curl examples, and `/actuator/refresh`.

## Run locally

**0. PostgreSQL (local install)**

Create four databases in pgAdmin (or run `scripts/create-local-databases.sql` against the `postgres` database).

```bash
export POSTGRES_PASSWORD='your-postgres-user-password'
```

Services use user **`postgres`** and databases `owner_service`, `pets_service`, `vets_service`, `genai_service` on `localhost:5432` (see `config/application-dev.yml` and `config/*-service.yml`). Config Server defaults to **native** (local `config/`); use `SPRING_PROFILES_ACTIVE=git` to load from GitHub instead.

**1. Optional observability**

```bash
docker compose up -d zipkin
```

**2. Start infrastructure** (separate terminals, from repo root — **config-server first**)

```bash
./mvnw -pl config-server spring-boot:run
./mvnw -pl discovery-server spring-boot:run
./mvnw -pl admin-server spring-boot:run
./mvnw -pl api-gateway spring-boot:run
```

**3. Start business services**

```bash
./mvnw -pl owner-service spring-boot:run
./mvnw -pl genai-service spring-boot:run
./mvnw -pl vets-service spring-boot:run
./mvnw -pl pets-service spring-boot:run
```

**4. Call through the gateway (8080)**

```bash
curl http://localhost:8080/api/health        # routed per service — use service-specific paths
curl http://localhost:8081/api/health      # owner-service direct
curl http://localhost:8084/api/pets?ownerId=1
curl http://localhost:8083/api/vets/1/care-overview
```

Build all modules:

```bash
./mvnw clean package -DskipTests
```

## Stack

- Spring Boot 4.2 · Spring Cloud 2025.1.6
- Eureka · Config Server · Gateway · Boot Admin · Micrometer → Zipkin
- JPA + H2 per service (dev); PostgreSQL images in `docker-compose.yml` for later profiles

## Next steps

- Spring Security (JWT), API gateway auth filters
- Replace GenAI stubs with Spring AI + pgvector
- Per-service PostgreSQL config profiles in Config Server
- Contract tests and CI for independent deploys