# Spring Cloud Config Server — PetUniverse

## What lives where

| Location | Purpose |
|----------|---------|
| `config/` (repo root) | **Source of truth** for all shared and per-service YAML |
| `config-server/` | App that serves `config/` over HTTP |

Clients use `spring.application.name` + `spring.profiles.active` to fetch:

`http://localhost:8888/{application}/{profile}`

Example: `http://localhost:8888/owner-service/dev`

## Run Config Server

**Native (local, default)** — files packaged from `config/` into the config-server JAR:

```bash
./mvnw -pl config-server spring-boot:run
```

**Git (like production)** — clones your GitHub repo and reads the `config/` folder:

```bash
export SPRING_PROFILES_ACTIVE=git
# optional if not using default repo in application-git.yml:
# export PETUNIVERSE_CONFIG_GIT_URI=https://github.com/amolmate/pet-universe.git
./mvnw -pl config-server spring-boot:run
```

Start **config-server first**, then other services so they load central settings on startup.

## Verify

```bash
curl -s http://localhost:8888/owner-service/dev | head
curl -s http://localhost:8888/actuator/health
```

After **owner-service** is up with profile `dev`:

```bash
curl -s http://localhost:8081/api/health
```

You should see `environment: dev` and `configMessage` from `config/application-dev.yml`.

## Refresh without restart

`owner-service` exposes `@RefreshScope` beans (`PlatformProperties`). After editing YAML in `config/`:

1. Restart config-server (native) or push to Git (git profile + restart config-server).
2. Reload the client:

```bash
curl -X POST http://localhost:8081/actuator/refresh
curl -s http://localhost:8081/api/health
```

## File naming

| File | Applies to |
|------|------------|
| `application.yml` | All services |
| `application-dev.yml` | All services when profile `dev` is active |
| `owner-service.yml` | Only `owner-service` |
| `owner-service-dev.yml` | Optional overrides for owner + dev |

Same pattern for `pets-service`, `vets-service`, etc.