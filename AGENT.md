# Projet User / Blog API

API REST de blog développée avec **Spring Boot 3.5** et **Java 17**.

## Fonctionnalités
- Gestion des utilisateurs, articles (posts), commentaires et tags
- Authentification et autorisation par **JWT** (Spring Security)
- Persistance avec Spring Data JPA (MySQL en production, H2 en local/test)
- Validation des données avec Bean Validation

## Structure
- `controller` : endpoints REST du blog
- `service` : logique métier
- `entities` / `repositories` / `dtos` : modèle de données et accès aux données
- `sec` : configuration de sécurité, authentification et filtre JWT

## Lancement
```bash
./mvnw spring-boot:run
```
Un `Dockerfile` et un `docker-compose.yml` sont aussi fournis.
