# Tier List Clean Archi

API REST de classement de logos de marques en tier list (S à D), avec export en PDF.

Le projet sert d'exercice d'application de la Clean Architecture et de l'architecture hexagonale : le domaine est isolé de Spring, de la base de données et des services externes.

## Fonctionnalités

- Inscription et connexion, avec une authentification JWT sans état.
- Recherche de logos de marques via l'API Logo.dev.
- Ajout de logos au catalogue disponible, dans la limite de 10 logos.
- Consultation et mise à jour de la tier list de l'utilisateur, répartie en cinq niveaux (S, A, B, C, D).
- Génération de la tier list en PDF et stockage du fichier dans un stockage objet compatible S3 (MinIO).
- Documentation de l'API avec OpenAPI.

## Choix techniques

| Domaine | Choix | Raison |
|---|---|---|
| Langage | Java 21 | Version LTS ; les DTO web sont des records |
| Framework | Spring Boot 4 | Injection de dépendances, web et sécurité. Spring reste cantonné à la couche infrastructure |
| Persistance | PostgreSQL, Spring Data JPA, Flyway | Schéma versionné par migrations SQL ; les entités JPA sont séparées des entités du domaine |
| Stockage de fichiers | MinIO | Stockage objet compatible S3, qu'on peut remplacer par AWS S3 sans toucher au domaine |
| PDF | OpenPDF | Bibliothèque open source ; elle est isolée derrière le port `PdfGenerator` |
| Sécurité | Spring Security, JJWT, BCrypt | Le hachage et les tokens sont exposés au domaine via les ports `PasswordEncoder` et `TokenProvider` |
| Tests | JUnit 5, Testcontainers | Tests d'intégration des adapters contre de vraies dépendances (MinIO) |

## Architecture

```
domain/                        Cœur métier, sans dépendance à un framework
  <contexte>/                  Entités et value objects (User, Logo, TierList, Tier)
  <contexte>/port/api/         Ports entrants : interfaces des cas d'usage
  <contexte>/port/spi/         Ports sortants : dépôts, PDF, stockage, recherche
application/                   Implémentation des cas d'usage (services)
infrastructure/
  web/                         Contrôleurs REST, DTO de requête et de réponse, mappers
  persistence/jpa/             Adapters JPA, entités et mappers
  persistence/minio/           Adapter de stockage des PDF
  openpdf/                     Adapter de génération de PDF
  logodev/                     Adapter de recherche de logos
  security/                    Adapters JWT et BCrypt, configuration de sécurité
  bootstrap/                   Jeu de données de développement
```

Les dépendances vont toujours vers le domaine :

```
web -> port/api <- application -> port/spi <- adapters (JPA, MinIO, OpenPDF, Logo.dev)
```

Trois contextes métier structurent le code : `auth`, `logo` et `tierlist`.

## Installation

Prérequis : Java 21, Docker, une base PostgreSQL locale (`clean_archi`) et une clé API [Logo.dev](https://logo.dev).

```bash
git clone https://github.com/leRourou/clean-archi_tier-list.git
cd clean-archi_tier-list

docker compose up -d                  # MinIO : API sur le port 9000, console sur le port 9001
createdb clean_archi                  # ou via le conteneur PostgreSQL de votre choix

export LOGO_DEV_API_KEY=<votre_clé>
./gradlew bootRun --args='--spring.profiles.active=dev'
```

L'API écoute sur `http://localhost:8000`. Le profil `dev` charge un jeu de données de démonstration. La documentation interactive est disponible sur `http://localhost:8000/swagger-ui/index.html`.

Les identifiants PostgreSQL et MinIO se configurent dans `src/main/resources/application.properties`.

## Endpoints

| Méthode | Route | Rôle |
|---|---|---|
| POST | `/api/auth/signup` | Inscription |
| POST | `/api/auth/login` | Connexion, renvoie un JWT |
| POST | `/api/auth/me` | Utilisateur courant |
| GET | `/api/logos/search` | Recherche de logos (Logo.dev) |
| GET, POST | `/api/logos/available` | Catalogue des logos disponibles |
| GET, PUT | `/api/tierlist` | Lecture et mise à jour de la tier list |
| GET | `/api/tierlist/pdf` | Export PDF |

## Tests

```bash
./gradlew test
```

Les tests d'intégration lancent MinIO avec Testcontainers ; Docker doit donc être démarré.
