# Activité Pratique N°1 : Implémentation d'un Micro-service Bancaire

Ce projet s'inscrit dans le cadre du cours de **Systèmes Distribués et Architectures Agentiques**. Il illustre la conception et la mise en œuvre pratique d'un micro-service autonome de gestion de comptes bancaires exposant plusieurs interfaces d'accès aux données (**REST**, **Spring Data REST** avec projections, et **GraphQL**).

---

## 📋 Table des matières
* [🚀 À propos du projet](#-à-propos-du-projet)
* [🛠️ Stack Technique](#️-stack-technique)
* [⚙️ Prérequis](#️-prérequis)
* [▶️ Installation et exécution](#️-installation-et-exécution)
* [🔌 Fonctionnalités & Endpoints](#-fonctionnalités--endpoints)
* [📁 Structure du projet](#-structure-du-projet)
* [📸 Démonstration & Screenshots](#-démonstration--screenshots)

---

## 🚀 À propos du projet

Cette première activité pratique a pour objectif de concevoir, développer et tester un premier **micro-service indépendant** avec **Spring Boot**. Elle met en œuvre :
* La persistance relationnelle en mémoire avec **Spring Data JPA** et **H2**.
* La séparation propre entre les couches (**Entités**, **DTOs**, **Mappers**, **Services**, **Contrôleurs**).
* La comparaison de trois approches d'exposition d'API : **REST classique**, **Spring Data REST** (HATEOAS & Projections) et **GraphQL**.
* La documentation interactive et les tests automatisés des endpoints via **Swagger UI** et **Postman**.

---

## 🛠️ Stack Technique

* **Langage :** Java 17+
* **Framework :** Spring Boot (Spring Web, Spring Data JPA, Spring Data REST, Spring for GraphQL)
* **Base de données :** H2 Database (In-Memory)
* **Documentation API :** Springdoc OpenAPI (Swagger UI)
* **Outils & Utilitaires :** Lombok, Maven, Postman

---

## ⚙️ Prérequis

Avant de lancer le projet, assurez-vous d'avoir installé sur votre machine :
* **Java (JDK 17 ou supérieur)**
* **Maven 3.8+** (ou utilisation du wrapper intégré `./mvnw`)
* **Git**
* Un client API (**Postman**, **Insomnia** ou `curl`) pour tester les requêtes REST et GraphQL.

---

## ▶️ Installation et exécution

1. **Cloner le dépôt et accéder au dossier du TP :**
   ```bash
   git clone https://github.com/tahaELKHAILI/SystemesDistribuesAgentique
   cd "SystemesDistribuesAgentique/Activité Pratique N°1 - Implémentation d'un micro-service"
   ```

2. **Lancer l'application avec Maven :**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Accéder aux interfaces de test :**
   * **Swagger UI (API REST) :** `http://localhost:8080/swagger-ui.html`
   * **GraphiQL (Interface GraphQL) :** `http://localhost:8080/graphiql`
   * **Spring Data REST :** `http://localhost:8080/bankAccounts`
   * **Console H2 :** `http://localhost:8080/h2-console/`
`

---

## 🔌 Fonctionnalités & Endpoints

* **API REST (`BankAccountRestController`) :** Opérations CRUD complètes (`GET`, `POST`, `PUT`, `DELETE`) manipulées via des DTOs et documentées avec OpenAPI.
* **Spring Data REST :** Exposition automatique du repository avec support HATEOAS, **Projections** personnalisées et recherche filtrée par type de compte (`CURRENT_ACCOUNT`, `SAVING_ACCOUNT`).
* **API GraphQL (`BankAccountGraphQLController`) :** Requêtes (`Queries`) pour lister ou consulter un compte par identifiant, et mutations (`Mutations`) pour l'ajout, la mise à jour et la suppression de comptes.

---

## 📸 Démonstration & Screenshots

### 1. Documentation & Tests via Swagger UI

![Swagger Overview](./screenshots/Swagger/Swagger.png)

<details>
<summary><b>Voir les opérations CRUD sur Swagger UI</b></summary>

#### Consulter tous les comptes (`GET`)
![Display all accounts](./screenshots/Swagger/Swagger_GetAll.png)

#### Consulter un compte par ID (`GET`)
![Display account by ID](./screenshots/Swagger/Swagger_GetByID.png)

#### Créer un compte (`POST`)
![Create account](./screenshots/Swagger/Swagger_CreateAccount.png)

#### Mettre à jour un compte (`PUT`)
![Update account](./screenshots/Swagger/Swagger_UpdateAccount.png)

#### Supprimer un compte (`DELETE`)
![Delete account](./screenshots/Swagger/Swagger_DeleteAccount.png)

</details>

---

### 2. Tests d'API avec Postman

![Postman Collection](./screenshots/Postman/Postman.png)

<details>
<summary><b>Voir les requêtes et réponses sur Postman</b></summary>

#### Consulter tous les comptes
![Display all accounts](./screenshots/Postman/Postman_GetAccounts.png)

#### Consulter un compte par ID
![Display account by ID](./screenshots/Postman/Postman_GetAccount.png)

#### Créer un compte
![Create account](./screenshots/Postman/Postman_CreateAccount.png)

#### Mettre à jour un compte
![Update account](./screenshots/Postman/Postman_UpdateAccount.png)

#### Supprimer un compte
![Delete account](./screenshots/Postman/Postman_DeleteAccount.png)

</details>

---

### 3. Spring Data REST & Projections

<details open>
<summary><b>Voir les endpoints HATEOAS, Projections et Recherches</b></summary>

#### Liste de tous les comptes
![Display all accounts](./screenshots/Spring%20Data%20Rest/dataRest_AllAccounts.png)

#### Consultation d'un compte par ID
![Display account by ID](./screenshots/Spring%20Data%20Rest/dataRest_Account.png)

#### Utilisation d'une Projection
![Projection](./screenshots/Spring%20Data%20Rest/dataRest_Projction.png)

#### Recherche de comptes par Type
![Display account by Type](./screenshots/Spring%20Data%20Rest/dataRest_SearchbyType.png)

</details>

---

### 4. API GraphQL (Queries & Mutations)

<details open>
<summary><b>Voir les requêtes et mutations GraphQL</b></summary>

#### Lister tous les comptes (`Query`)
![Display all accounts](./screenshots/graphql/Graphql_listAccounts.png)

#### Ajouter un compte (`Mutation`)
![Create account](./screenshots/graphql/Graphql_AddAccount.png)

#### Modifier un compte (`Mutation`)
![Update account](./screenshots/graphql/Graphql_UpdateAccount.png)

#### Supprimer un compte (`Mutation`)
![Delete account](./screenshots/graphql/Graphql_DeleteAccount.png)

</details>
