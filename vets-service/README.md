# vets-service

Veterinarian domain microservice (port **8083**). Own **H2/Postgres** database — no shared tables with owner/pets services.

## Responsibilities

| Area | API base | Notes |
|------|----------|--------|
| **Veterinarians** | `/api/vets` | CRUD + detail view |
| **Veterinary services** (offerings) | `/api/veterinary-services` | Price list per vet |
| **Owner ↔ vet links** | `/api/vets/{vetId}/owners/...` | Many-to-many by id |
| **Vet login (demo)** | `POST /api/auth/vets/login` | Replace with JWT later |
| **Care overview** | `GET /api/vets/{id}/care-overview` | Calls pets-service |

## Veterinarian APIs

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/vets` | List vets (`?specialty=General` optional) |
| `GET` | `/api/vets/{id}` | Basic vet profile |
| `GET` | `/api/vets/{id}/details` | Profile + linked owner ids + veterinary services |
| `POST` | `/api/vets` | Create vet |
| `PUT` | `/api/vets/{id}` | Update name & specialty |
| `DELETE` | `/api/vets/{id}` | Delete vet and related links/offerings |

## Veterinary service (catalog) APIs

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/veterinary-services` | All offerings (`?vetId=` filter) |
| `GET` | `/api/veterinary-services/{id}` | One offering |
| `GET` | `/api/vets/{vetId}/veterinary-services` | Offerings for one vet |
| `POST` | `/api/veterinary-services` | Create offering |
| `PUT` | `/api/veterinary-services/{id}` | Update offering |
| `DELETE` | `/api/veterinary-services/{id}` | Remove offering |

## Run

```bash
# config-server + discovery first, then:
./mvnw -pl vets-service spring-boot:run
curl -s http://localhost:8083/api/vets/1/details
```

Demo login: `vet@petuniverse.com` / `vet123`