-- Runs once, on first initialisation of an empty data volume,
-- as POSTGRES_USER against POSTGRES_DB (DB_TABLE).
CREATE SCHEMA IF NOT EXISTS inventory AUTHORIZATION CURRENT_USER;
