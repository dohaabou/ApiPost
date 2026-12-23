# AGENT

## Description du projet

Application Java / Spring Boot (Maven) de type blog, exposant une API REST.

- **Domaine** : utilisateurs, articles (posts), commentaires et tags.
- **Sécurité** : authentification par JWT (inscription et connexion via `AuthController`, filtre `JwtAuthFilter`, configuration Spring Security).
- **Architecture** : controller → service → repository (Spring Data), avec des DTO pour les échanges.
- **Tests** : tests unitaires du contrôleur et du service (`BlogControllerTest`, `BlogServiceTest`).
- **Déploiement** : `Dockerfile` et `docker-compose.yml` fournis.
