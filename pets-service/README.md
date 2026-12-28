# pets-service

Pet registry microservice (port **8084**). Own **H2/Postgres** database (`pets` table). References owners by **`ownerId`** only (validated via **owner-service** on register).

## APIs

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/pets` | List pets (`?ownerId=`, `?species=` optional) |
| `GET` | `/api/pets/{id}` | Pet profile |
| `GET` | `/api/pets/{id}/details` | Pet + owner summary from owner-service |
| `POST` | `/api/pets` | **Register** a pet |
| `PUT` | `/api/pets/{id}` | **Update** pet information |
| `DELETE` | `/api/pets/{id}` | Remove pet |

### Register (example)

```json
{
  "ownerId": 1,
  "name": "Cocoa",
  "species": "Rabbit",
  "birthDate": "2023-06-01",
  "notes": "Needs timothy hay daily"
}
```

## Run

```bash
# owner-service + discovery (for owner validation/details), then:
./mvnw -pl pets-service spring-boot:run
curl -s http://localhost:8084/api/pets?ownerId=1
curl -s http://localhost:8084/api/pets/1/details
```

Demo data: pets for **owner id 1** (seeded when `petuniverse.pets.demo-data-enabled` is true).