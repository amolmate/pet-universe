-- Run in pgAdmin Query Tool (connected to postgres) or:
-- PGPASSWORD='your-password' /Library/PostgreSQL/19/bin/psql -h localhost -U postgres -d postgres -f scripts/create-local-databases.sql

CREATE DATABASE owner_service;
CREATE DATABASE pets_service;
CREATE DATABASE vets_service;
CREATE DATABASE genai_service;