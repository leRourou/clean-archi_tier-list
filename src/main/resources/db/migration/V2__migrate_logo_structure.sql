-- Migration V2: Ajout du support MinIO pour le stockage des images
-- Cette migration ajoute les champs nécessaires pour stocker les images dans MinIO

-- 1. Renommer la colonne image_url en source_image_url
ALTER TABLE logo RENAME COLUMN image_url TO source_image_url;

-- 2. Ajouter la nouvelle colonne store_image_key pour la clé MinIO
ALTER TABLE logo ADD COLUMN store_image_key VARCHAR(512);

-- 3. Réorganiser l'ordre des colonnes pour correspondre à l'entité JPA (optionnel, PostgreSQL ne supporte pas vraiment le réordonnancement)
-- L'ordre sera: id, nom, source_image_url, store_image_key

-- Note: Les logos existants auront store_image_key NULL
-- Ils devront être ré-uploadés vers MinIO ou vous devrez exécuter un script de migration de données séparé
