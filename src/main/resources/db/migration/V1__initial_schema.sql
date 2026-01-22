-- Migration V1: Schéma initial
-- Cette migration représente l'état initial de la base de données avant les modifications MinIO

CREATE TABLE IF NOT EXISTS logo (
    id UUID PRIMARY KEY,
    image_url VARCHAR(2048) NOT NULL,
    nom VARCHAR(255) NOT NULL
);

-- Si la table existe déjà (créée par Hibernate), cette migration ne fera rien grâce à IF NOT EXISTS
