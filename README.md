# MedApp � Architecture microservices (Spring Boot)

Application de gestion de dossiers patients avec le calcul de risque de diab�te.  
Stack : **Spring Boot 3**, **Spring Cloud Gateway**, **Thymeleaf**, **MySQL**, **MongoDB**, **Docker/Compose**.

---

##  Vue d�ensemble

- **front-service (8085)** : IU web (Thymeleaf) pour lister/�diter les patients - ajouter des notes - afficher le badge de risque.
- **api-gateway (8080)** : reverse proxy (Spring Cloud Gateway) + Autentification basique (admin/admin123). Route vers chaque microservice.
- **patient-service (8081)** : G�re les CRUD patients (MySQL + Flyway).
- **note-service (8082)** : G�re les CRUD notes (MongoDB, @CreatedDate via Spring Data Mongo Auditing).
- **risk-service (8083)** : appelle patients + notes via la Gateway et calcule le **niveau de risque**.


##  Images des microservices


REPOSITORY                   TAG       IMAGE ID          SIZE
workspace9-api-gateway       latest    c3f975dc1a9b      478MB
workspace9-front-service     latest    c572dec99048      453MB
workspace9-risk-service      latest    c9d9ae2fa817      449MB
workspace9-patient-service   latest    8560f19af1cc      498MB
workspace9-note-service      latest    ae32447efc61      461MB

