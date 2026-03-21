# Achat En Ligne - Microservice (Spring Boot)

> **Devoir Java — Master 2 GL | Groupe ISI**

Application de gestion d'achats en ligne développée avec **Spring Boot 3.2**, sécurisée par **JWT**, avec une base de données **H2** en mémoire et une documentation **Swagger UI**.

---

## Table des matières

- [Stack technique](#stack-technique)
- [Architecture du projet](#architecture-du-projet)
- [Lancement de l'application](#lancement-de-lapplication)
- [Endpoints de l'API](#endpoints-de-lapi)
- [Tests effectués](#tests-effectués)
  - [1. Interface graphique Swagger](#1-interface-graphique-swagger)
  - [2. Authentification (Register + Login)](#2-authentification-register--login)
  - [3. Authentification JWT dans Swagger](#3-authentification-jwt-dans-swagger)
  - [4. CRUD UserAccount](#4-crud-useraccount)
  - [5. CRUD Produits](#5-crud-produits)
  - [6. CRUD Achats](#6-crud-achats)
  - [7. CRUD Ventes](#7-crud-ventes)
  - [8. Tests de validation](#8-tests-de-validation)
  - [9. Tests de sécurité](#9-tests-de-sécurité)
- [Résumé des résultats](#résumé-des-résultats)

---

## Stack technique

| Technologie | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.1 |
| JWT (jjwt) | 0.11.5 |
| H2 Database | En mémoire |
| Hibernate/JPA | 6.3.1 |
| Lombok | 1.18.36 |
| Swagger (springdoc-openapi) | 2.3.0 |
| Caffeine Cache | 3.x |
| Maven | 3.9+ |

---

## Architecture du projet

```
src/main/java/com/groupeisi/company/
├── AchatEnLigneMsApplication.java          # Point d'entrée
├── config/
│   ├── GlobalExceptionHandler.java         # Gestion centralisée des erreurs
│   ├── SecurityConfig.java                 # Configuration Spring Security + JWT
│   └── SwaggerConfig.java                  # Configuration Swagger/OpenAPI
├── controller/
│   ├── AuthController.java                 # Register + Login (endpoints publics)
│   ├── UserAccountController.java          # CRUD utilisateurs
│   ├── ProduitsController.java             # CRUD produits
│   ├── AchatsController.java               # CRUD achats
│   └── VentesController.java               # CRUD ventes
├── dto/
│   ├── AuthRequestDto.java                 # Email + Password (avec @Valid)
│   ├── AuthResponseDto.java                # Token JWT
│   ├── UserAccountDto.java                 # DTO utilisateur (password masqué)
│   ├── ProduitsDto.java                    # DTO produit
│   ├── AchatsDto.java                      # DTO achat
│   └── VentesDto.java                      # DTO vente
├── entities/
│   ├── UserAccount.java
│   ├── Produits.java
│   ├── Achats.java
│   └── Ventes.java
├── mapper/
│   ├── UserAccountMapper.java
│   ├── ProduitsMapper.java
│   ├── AchatsMapper.java
│   └── VentesMapper.java
├── repository/
│   ├── UserAccountRepository.java
│   ├── ProduitsRepository.java
│   ├── AchatsRepository.java
│   └── VentesRepository.java
├── security/
│   ├── JwtFilter.java                      # Filtre JWT
│   ├── JwtUtil.java                        # Génération/validation token
│   └── UserDetailsServiceImpl.java
└── service/
    ├── UserAccountService.java
    ├── ProduitsService.java
    ├── AchatsService.java
    └── VentesService.java
```

---

## Lancement de l'application

```bash
# Compiler et lancer
mvn spring-boot:run
```

L'application démarre sur **http://localhost:8080**

| URL | Description |
|---|---|
| http://localhost:8080/swagger-ui.html | Interface Swagger UI |
| http://localhost:8080/h2-console | Console H2 (JDBC URL: `jdbc:h2:mem:achatdb`) |

---

## Endpoints de l'API

### Authentification (publics — pas de token requis)

| Méthode | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Créer un compte |
| POST | `/api/auth/login` | Se connecter → recevoir un token JWT |

### UserAccount (token JWT requis)

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/users` | Lister tous les utilisateurs |
| GET | `/api/users/{id}` | Récupérer un utilisateur par ID |
| POST | `/api/users` | Créer un utilisateur |
| PUT | `/api/users/{id}` | Modifier un utilisateur |
| DELETE | `/api/users/{id}` | Supprimer un utilisateur |

### Produits (token JWT requis)

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/produits` | Lister tous les produits |
| GET | `/api/produits/{id}` | Récupérer un produit par ID |
| GET | `/api/produits/ref/{ref}` | Récupérer un produit par référence |
| GET | `/api/produits/user/{userId}` | Récupérer les produits par userId |
| POST | `/api/produits` | Créer un produit |
| PUT | `/api/produits/{id}` | Modifier un produit |
| DELETE | `/api/produits/{id}` | Supprimer un produit |

### Achats (token JWT requis)

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/achats` | Lister tous les achats |
| GET | `/api/achats/{id}` | Récupérer un achat par ID |
| GET | `/api/achats/user/{userId}` | Récupérer les achats par userId |
| GET | `/api/achats/product/{productId}` | Récupérer les achats par productId |
| POST | `/api/achats` | Créer un achat |
| PUT | `/api/achats/{id}` | Modifier un achat |
| DELETE | `/api/achats/{id}` | Supprimer un achat |

### Ventes (token JWT requis)

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/ventes` | Lister toutes les ventes |
| GET | `/api/ventes/{id}` | Récupérer une vente par ID |
| GET | `/api/ventes/user/{userId}` | Récupérer les ventes par userId |
| GET | `/api/ventes/product/{productId}` | Récupérer les ventes par productId |
| POST | `/api/ventes` | Créer une vente |
| PUT | `/api/ventes/{id}` | Modifier une vente |
| DELETE | `/api/ventes/{id}` | Supprimer une vente |

---

## Tests effectués

Tous les tests ont été réalisés via **Swagger UI** (http://localhost:8080/swagger-ui.html).  
Les captures d'écran sont disponibles dans le dossier [`TEST - INFO - CAPTURE/`](TEST%20-%20INFO%20-%20CAPTURE/).

---

### 1. Interface graphique Swagger

Accès à l'interface Swagger UI avec la liste de tous les endpoints disponibles.

| Capture | Description |
|---|---|
| ![Interface graphique](TEST%20-%20INFO%20-%20CAPTURE/INTERFACE%20GRAPHIQUE.png) | Page d'accueil Swagger UI |
| ![Interface graphique Pt2](TEST%20-%20INFO%20-%20CAPTURE/INTERFACE%20GRAPHIQUE%20PT2.png) | Suite des endpoints |
| ![Interface graphique Pt3](TEST%20-%20INFO%20-%20CAPTURE/INTERFACE%20GRAPHIQUE%20PT3.png) | Schémas des DTOs |

---

### 2. Authentification (Register + Login)

#### Register — `POST /api/auth/register`

```json
{
  "email": "admin@groupeisi.com",
  "password": "password123"
}
```

| Capture | Description |
|---|---|
| ![Register](TEST%20-%20INFO%20-%20CAPTURE/TEST%20REGISTER.png) | Envoi de la requête register |
| ![Register réussi](TEST%20-%20INFO%20-%20CAPTURE/TEST%20REGISTER%20REUSSI.png) | **201** — Compte créé, password masqué dans la réponse |

#### Login — `POST /api/auth/login`

```json
{
  "email": "admin@groupeisi.com",
  "password": "password123"
}
```

| Capture | Description |
|---|---|
| ![Login](TEST%20-%20INFO%20-%20CAPTURE/TEST%20LOGIN.png) | Envoi de la requête login |
| ![Login réussi](TEST%20-%20INFO%20-%20CAPTURE/TEST%20LOGIN%20REUSSI.png) | **200** — Token JWT reçu |

---

### 3. Authentification JWT dans Swagger

Après le login, le token JWT est copié et renseigné dans le bouton **Authorize** de Swagger (`Bearer <token>`).

| Capture | Description |
|---|---|
| ![Auth avec token](TEST%20-%20INFO%20-%20CAPTURE/TEST%20AUTHENTIF%20AVEC%20LE%20TOKEN%20GENERE.png) | Saisie du token dans Authorize |
| ![Auth avec token Pt2](TEST%20-%20INFO%20-%20CAPTURE/TEST%20AUTHENTIF%20AVEC%20LE%20TOKEN%20GENERE%20PT2%20.png) | Confirmation de l'autorisation |
| ![Auth avec token Pt3](TEST%20-%20INFO%20-%20CAPTURE/TEST%20AUTHENTIF%20AVEC%20LE%20TOKEN%20GENERE%20PT3.png) | Cadenas fermé — authentifié |

---

### 4. CRUD UserAccount

#### Lister tous les utilisateurs — `GET /api/users`

| Capture | Description |
|---|---|
| ![List users réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20USER%20REUSSI.png) | **200** — Liste des utilisateurs (sans password) |

#### Récupérer par ID — `GET /api/users/1`

| Capture | Description |
|---|---|
| ![List user par ID échec](TEST%20-%20INFO%20-%20CAPTURE/LIST%20USER%20PAR%20ID%20ECHEC.png) | **403** — Tentative sans token (test sécurité) |
| ![List user par ID réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20USER%20PAR%20ID%20REUSSI.png) | **200** — Utilisateur récupéré avec token |

#### Créer un utilisateur — `POST /api/users`

```json
{
  "email": "user2@groupeisi.com",
  "password": "pass789"
}
```

| Capture | Description |
|---|---|
| ![Créer user 2](TEST%20-%20INFO%20-%20CAPTURE/CREE%20USER%202.png) | Envoi de la requête |
| ![Créer user 2 réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20USER%202%20REUSSI.png) | **201** — Utilisateur 2 créé |

#### Modifier un utilisateur — `PUT /api/users/1`

```json
{
  "email": "admin-updated@groupeisi.com",
  "password": "newpass456"
}
```

| Capture | Description |
|---|---|
| ![Modifier user](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20USER.png) | Envoi de la modification |
| ![Modifier user réussi](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20USER%20REUSSI.png) | **200** — Email mis à jour |

#### Supprimer un utilisateur — `DELETE /api/users/2`

| Capture | Description |
|---|---|
| ![Supprimer user](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20USER.png) | Envoi de la suppression |
| ![Supprimer user réussi](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20USER%20REUSSI.png) | **204 No Content** — Utilisateur supprimé |

---

### 5. CRUD Produits

#### Créer un produit — `POST /api/produits`

```json
{
  "ref": "PROD-001",
  "name": "Laptop HP",
  "stock": 25.0,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer produit](TEST%20-%20INFO%20-%20CAPTURE/CREE%20PRODUIT.png) | Envoi de la requête |
| ![Créer produit réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20PRODUIT%20REUSSI.png) | **201** — Produit créé |

#### Créer un 2ème produit — `POST /api/produits`

```json
{
  "ref": "PROD-002",
  "name": "Clavier Logitech",
  "stock": 100.0,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer produit 2](TEST%20-%20INFO%20-%20CAPTURE/CREE%20PRODUIT%202.png) | **201** — Produit 2 créé |

#### Lister tous les produits — `GET /api/produits`

| Capture | Description |
|---|---|
| ![List tous produits](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20PRODUITS.png) | Envoi de la requête |
| ![List tous produits réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20PRODUITS%20REUSSI.png) | **200** — 2 produits listés |

#### Récupérer par ID — `GET /api/produits/1`

| Capture | Description |
|---|---|
| ![List produit par ID](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20ID.png) | Envoi de la requête |
| ![List produit par ID réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20ID%20REUSSI.png) | **200** — Produit récupéré |

#### Récupérer par référence — `GET /api/produits/ref/PROD-001`

| Capture | Description |
|---|---|
| ![List produit par ref](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20REF.png) | Envoi de la requête |
| ![List produit par ref réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20REF%20REUSSI.png) | **200** — Produit trouvé par référence |

#### Récupérer par userId — `GET /api/produits/user/1`

| Capture | Description |
|---|---|
| ![List produit par userId](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20IDUSER.png) | Envoi de la requête |
| ![List produit par userId réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20PRODUITS%20PAR%20IDUSER%20REUSSI.png) | **200** — Produits de l'utilisateur 1 |

#### Modifier un produit — `PUT /api/produits/1`

```json
{
  "ref": "PROD-001",
  "name": "Laptop HP Pro",
  "stock": 20.0,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Modifier produit](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20PRODUIT.png) | Envoi de la modification |
| ![Modifier produit réussi](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20PRODUIT%20REUSSI.png) | **200** — Produit mis à jour |

#### Supprimer un produit — `DELETE /api/produits/2`

| Capture | Description |
|---|---|
| ![Supprimer produit](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20PROD.png) | Envoi de la suppression |
| ![Supprimer produit réussi](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20PROD%20REUSSI.png) | **204 No Content** — Produit supprimé |

---

### 6. CRUD Achats

#### Créer un achat — `POST /api/achats`

```json
{
  "dateP": "2026-03-20",
  "quantity": 3.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer achat 1](TEST%20-%20INFO%20-%20CAPTURE/CREE%20ACHAT%201.png) | Envoi de la requête |
| ![Créer achat 1 réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20ACHAT%201%20REUSSI.png) | **201** — Achat créé |

#### Créer un 2ème achat — `POST /api/achats`

```json
{
  "dateP": "2026-03-21",
  "quantity": 5.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer achat 2](TEST%20-%20INFO%20-%20CAPTURE/CREE%20ACHAT%202.png) | Envoi de la requête |
| ![Créer achat 2 réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20ACHAT%202%20REUSSI.png) | **201** — Achat 2 créé |

#### Lister tous les achats — `GET /api/achats`

| Capture | Description |
|---|---|
| ![List tous achats](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20ACHATS.png) | Envoi de la requête |
| ![List tous achats réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20ACHATS%20REUSSI.png) | **200** — 2 achats listés |

#### Récupérer par ID — `GET /api/achats/1`

| Capture | Description |
|---|---|
| ![List achat par ID](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20ID.png) | Envoi de la requête |
| ![List achat par ID réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20ID%20REUSSI.png) | **200** — Achat récupéré |

#### Récupérer par userId — `GET /api/achats/user/1`

| Capture | Description |
|---|---|
| ![List achat par userId](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20USERID.png) | Envoi de la requête |
| ![List achat par userId réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20USERID%20REUSSI.png) | **200** — Achats de l'utilisateur 1 |

#### Récupérer par productId — `GET /api/achats/product/1`

| Capture | Description |
|---|---|
| ![List achat par productId](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20PRODUCTID.png) | Envoi de la requête |
| ![List achat par productId réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20ACHAT%20PAR%20PRODUCTID%20REUSSI.png) | **200** — Achats du produit 1 |

#### Modifier un achat — `PUT /api/achats/1`

```json
{
  "dateP": "2026-03-22",
  "quantity": 10.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Modifier achat](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20ACHAT.png) | Envoi de la modification |
| ![Modifier achat réussi](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20ACHAT%20REUSSI.png) | **200** — Achat mis à jour |

#### Supprimer un achat — `DELETE /api/achats/2`

| Capture | Description |
|---|---|
| ![Supprimer achat](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20ACHAT.png) | Envoi de la suppression |
| ![Supprimer achat réussi](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20ACHAT%20REUSSI.png) | **204 No Content** — Achat supprimé |

---

### 7. CRUD Ventes

#### Créer une vente — `POST /api/ventes`

```json
{
  "dateP": "2026-03-20",
  "quantity": 2.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer vente 1](TEST%20-%20INFO%20-%20CAPTURE/CREE%20VENTE%201.png) | Envoi de la requête |
| ![Créer vente 1 réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20VENTE%201%20REUSSI.png) | **201** — Vente créée |

#### Créer une 2ème vente — `POST /api/ventes`

```json
{
  "dateP": "2026-03-21",
  "quantity": 7.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Créer vente 2](TEST%20-%20INFO%20-%20CAPTURE/CREE%20VENTE%202.png) | Envoi de la requête |
| ![Créer vente 2 réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20VENTE%202%20REUSSI.png) | **201** — Vente 2 créée |

#### Lister toutes les ventes — `GET /api/ventes`

| Capture | Description |
|---|---|
| ![List toutes ventes](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20VENTES.png) | Envoi de la requête |
| ![List toutes ventes réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20TOUS%20LES%20VENTES%20REUSSI.png) | **200** — 2 ventes listées |

#### Récupérer par ID — `GET /api/ventes/1`

| Capture | Description |
|---|---|
| ![List vente par ID](TEST%20-%20INFO%20-%20CAPTURE/LIST%20VENTE%20PAR%20ID.png) | **200** — Vente récupérée |

#### Récupérer par userId — `GET /api/ventes/user/1`

| Capture | Description |
|---|---|
| ![List ventes par userId](TEST%20-%20INFO%20-%20CAPTURE/LIST%20VENTES%20PAR%20IDUSER.png) | Envoi de la requête |
| ![List ventes par userId réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20VENTES%20PAR%20IDUSER%20REUSSI.png) | **200** — Ventes de l'utilisateur 1 |

#### Récupérer par productId — `GET /api/ventes/product/1`

| Capture | Description |
|---|---|
| ![List vente par productId](TEST%20-%20INFO%20-%20CAPTURE/LIST%20VENTE%20PAR%20PRODUCTID.png) | Envoi de la requête |
| ![List vente par productId réussi](TEST%20-%20INFO%20-%20CAPTURE/LIST%20VENTE%20PAR%20PRODUCTID%20REUSSI.png) | **200** — Ventes du produit 1 |

#### Modifier une vente — `PUT /api/ventes/1`

```json
{
  "dateP": "2026-03-25",
  "quantity": 15.0,
  "productId": 1,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Modifier vente](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20VENTE.png) | Envoi de la modification |
| ![Modifier vente réussi](TEST%20-%20INFO%20-%20CAPTURE/MODIF%20VENTE%20REUSSI.png) | **200** — Vente mise à jour |

#### Supprimer une vente — `DELETE /api/ventes/2`

| Capture | Description |
|---|---|
| ![Supprimer vente](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20VENTE.png) | Envoi de la suppression |
| ![Supprimer vente réussi](TEST%20-%20INFO%20-%20CAPTURE/SUPP%20VENTE%20REUSSI.png) | **204 No Content** — Vente supprimée |

---

### 8. Tests de validation

Les annotations `@Valid` + `@NotBlank`, `@Email`, `@Positive`, `@NotNull` sont testées en envoyant des données invalides.

#### Register avec email vide

```json
{
  "email": "",
  "password": "pass123"
}
```

#### Register avec email invalide

```json
{
  "email": "pas-un-email",
  "password": "pass123"
}
```

#### Produit sans champ obligatoire

```json
{
  "name": "Test",
  "stock": 5.0,
  "userId": 1
}
```

| Capture | Description |
|---|---|
| ![Validation](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20VALIDATION.png) | Envoi de données invalides |
| ![Validation 1](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20VALIDATION%201.png) | **400** — Message d'erreur de validation |
| ![Validation 2](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20VALIDATION%202.png) | **400** — Email invalide |
| ![Validation 3](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20VALIDATION%203.png) | **400** — Champ obligatoire manquant |
| ![Validation réussi](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20VALIDATION%20REUSSI.png) | Les validations fonctionnent correctement |

---

### 9. Tests de sécurité

#### Accès AVEC token — résultat attendu : `200 OK`

| Capture | Description |
|---|---|
| ![Sécurité avec token](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20SECURITE%20AVEC%20TOKEN.png) | **200** — Accès autorisé avec token JWT |

#### Accès SANS token — résultat attendu : `403 Forbidden`

| Capture | Description |
|---|---|
| ![Sécurité sans token](TEST%20-%20INFO%20-%20CAPTURE/TEST%20DE%20SECURITE%20SANS%20TOKEN.png) | **403** — Accès refusé sans token |

---

## Résumé des résultats

| # | Test | Méthode | Endpoint | Résultat |
|---|---|---|---|---|
| 1 | Register | POST | `/api/auth/register` | ✅ 201 |
| 2 | Login | POST | `/api/auth/login` | ✅ 200 + JWT |
| 3 | Lister users | GET | `/api/users` | ✅ 200 |
| 4 | User par ID | GET | `/api/users/1` | ✅ 200 |
| 5 | Créer user | POST | `/api/users` | ✅ 201 |
| 6 | Modifier user | PUT | `/api/users/1` | ✅ 200 |
| 7 | Supprimer user | DELETE | `/api/users/2` | ✅ 204 |
| 8 | Créer produit | POST | `/api/produits` | ✅ 201 |
| 9 | Lister produits | GET | `/api/produits` | ✅ 200 |
| 10 | Produit par ID | GET | `/api/produits/1` | ✅ 200 |
| 11 | Produit par ref | GET | `/api/produits/ref/PROD-001` | ✅ 200 |
| 12 | Produits par userId | GET | `/api/produits/user/1` | ✅ 200 |
| 13 | Modifier produit | PUT | `/api/produits/1` | ✅ 200 |
| 14 | Supprimer produit | DELETE | `/api/produits/2` | ✅ 204 |
| 15 | Créer achat | POST | `/api/achats` | ✅ 201 |
| 16 | Lister achats | GET | `/api/achats` | ✅ 200 |
| 17 | Achat par ID | GET | `/api/achats/1` | ✅ 200 |
| 18 | Achats par userId | GET | `/api/achats/user/1` | ✅ 200 |
| 19 | Achats par productId | GET | `/api/achats/product/1` | ✅ 200 |
| 20 | Modifier achat | PUT | `/api/achats/1` | ✅ 200 |
| 21 | Supprimer achat | DELETE | `/api/achats/2` | ✅ 204 |
| 22 | Créer vente | POST | `/api/ventes` | ✅ 201 |
| 23 | Lister ventes | GET | `/api/ventes` | ✅ 200 |
| 24 | Vente par ID | GET | `/api/ventes/1` | ✅ 200 |
| 25 | Ventes par userId | GET | `/api/ventes/user/1` | ✅ 200 |
| 26 | Ventes par productId | GET | `/api/ventes/product/1` | ✅ 200 |
| 27 | Modifier vente | PUT | `/api/ventes/1` | ✅ 200 |
| 28 | Supprimer vente | DELETE | `/api/ventes/2` | ✅ 204 |
| 29 | Validation email vide | POST | `/api/auth/register` | ✅ 400 |
| 30 | Validation email invalide | POST | `/api/auth/register` | ✅ 400 |
| 31 | Validation champ manquant | POST | `/api/produits` | ✅ 400 |
| 32 | Sécurité avec token | GET | `/api/users` | ✅ 200 |
| 33 | Sécurité sans token | GET | `/api/users` | ✅ 403 |

**33/33 tests passés — 100% de réussite**

---

## Créer un utilisateur — `POST /api/users`

| Capture | Description |
|---|---|
| ![Créer user](TEST%20-%20INFO%20-%20CAPTURE/CREE%20USER.png) | Envoi de la requête |
| ![Créer user réussi](TEST%20-%20INFO%20-%20CAPTURE/CREE%20USER%20REUSSI.png) | **201** — Premier utilisateur créé via register |
