# Activité Pratique N°2 : Architecture Micro-services & Agent IA (Spring Cloud, Spring AI & MCP)

Ce projet s'inscrit dans le cadre du cours de **Systèmes Distribués et Architectures Agentiques**. Il met en œuvre un écosystème complet de micro-services bancaires (**EBank**) intégrant la découverte de services, le routage dynamique, la tolérance aux pannes ainsi qu'un **Agent IA** connecté aux services métiers via le protocole **MCP (Model Context Protocol)**.

---

## 📋 Table des matières

* [🚀 À propos du projet](#-à-propos-du-projet)
* [🏛️ Architecture & Services](#️-architecture--services)
* [🛠️ Stack Technique](#️-stack-technique)
* [⚙️ Prérequis](#️-prérequis)
* [▶️ Installation et exécution](#️-installation-et-exécution)
* [🔌 Fonctionnalités & Endpoints](#-fonctionnalités--endpoints)
* [📸 Démonstration & Screenshots](#-démonstration--screenshots)

---

## 🚀 À propos du projet

L'application est divisée en deux grandes étapes :

1. **Partie 1 — Architecture Micro-services & Résilience :**
   * Développement des micro-services métiers `customer-service` et `ebank-service` (gestion des clients et des comptes bancaires).
   * Communication synchrone déclarative entre `ebank-service` et `customer-service` via **OpenFeign**.
   * Gestion de la tolérance aux pannes (**Fault Tolerance**) avec le pattern **Circuit Breaker** via **Resilience4j** (méthode de repli *fallback* en cas d'indisponibilité d'un service).
   * Mise en place des services techniques : **Discovery Service (Eureka)** et **API Gateway (Spring Cloud Gateway)** avec routage dynamique.

2. **Partie 2 — Agent IA, Protocole MCP & Bots Multi-Canaux :**
   * Développement du micro-service agentique `ebank-bot` basé sur **Spring AI**, doté d'une mémoire conversationnelle (`MessageChatMemoryAdvisor`) et d'un *System Prompt* dédié.
   * Exposition des fonctionnalités métiers de `customer-service` et `ebank-service` en tant qu'outils via l'annotation `@McpTool` (**MCP Server** en mode *Streamable HTTP*).
   * Connexion de l'agent IA en tant que **MCP Client** pour découvrir et invoquer dynamiquement les outils des micro-services.
   * Exposition de l'agent via une API REST, un **Bot Discord** (JDA) et un **Bot Telegram**.

---

## 🏛️ Architecture & Micro-services

| Module | Rôle | Port par défaut |
| :--- | :--- | :--- |
| **`discovery-service`** | Serveur d'enregistrement et de découverte des services (Netflix Eureka) | `8761` |
| **`gateway-service`** | Point d'entrée unique et routage dynamique vers les micro-services | `9999` |
| **`customer-service`** | Gestion des clients (CRUD + Serveur MCP `/mcp`) | `8081` |
| **`bankAccount-service`** | Gestion des comptes bancaires (CRUD + OpenFeign + Resilience4j + Serveur MCP `/mcp`) | `8082` |
| **`bank-ai-agent`** | Agent IA Spring AI (Client MCP + REST + Bot Discord + Bot Telegram) | `8080` |

---

## 🛠️ Stack Technique

* **Langage & Build :** Java 21, Maven Multi-Modules (`mvnw`)
* **Frameworks Core :** Spring Boot 3.5.x, Spring Cloud (Netflix Eureka, Gateway, OpenFeign)
* **Résilience :** Resilience4j (`@CircuitBreaker`)
* **IA & Agentique :** Spring AI, Ollama (`llama3.2:latest`) / OpenAI, Model Context Protocol (`spring-ai-mcp-server-webmvc`, `spring-ai-mcp-client`)
* **Persistance :** Spring Data JPA, H2 Database
* **Clients Messagerie :** Discord Bot (JDA), Telegram Bots API (`TelegramLongPollingBot`)
* **Tests & Documentation :** Springdoc OpenAPI (Swagger UI), Postman (HTTP & MCP Streamable), MCP Inspector

---

## ⚙️ Prérequis

* **Java 21+**
* **Maven 3.8+** (ou utilisation du wrapper `./mvnw` inclus à la racine)
* **LLM local ou Cloud :**
  * **Ollama** installé localement avec un modèle (ex. `ollama run llama3.2`), **ou** une clé API **OpenAI**
* **Tokens de Bots** (pour tester les canaux Discord et Telegram)

---

## ▶️ Installation et exécution

1. **Cloner le dépôt et accéder au projet `ebank-app` :**
   ```bash
   git clone https://github.com/tahaELKHAILI/SystemesDistribuesAgentique/tree/main
   cd "SystemesDistribuesAgentique/Projet - Systèmes Distribués Agentiques/ebank-app"
   ```

2. **Configurer le fichier `.env` dans `bank-ai-agent` :**
   Créez un fichier `.env` (ignoré par Git via `.gitignore`) dans `bank-ai-agent/` avec vos paramètres :
   ```env
   # Tokens Bots (Discord & Telegram)
   DISCORD_BOT_TOKEN=votre_token_discord
   TELEGRAM_BOT_TOKEN=votre_token_telegram
   ```
   > **Note technique :** Dans `bank-ai-agent/src/main/resources/application.properties`, veillez à conserver `eureka.client.jersey.enabled=false` afin d'éviter tout conflit de dépendance Jersey entre Eureka Client et la librairie Telegram.

3. **Démarrer les micro-services dans l'ordre suivant :**
   1. `discovery-service` (`http://localhost:8761`)
   2. `customer-service` (`http://localhost:8081`)
   3. `bankAccount-service` (`http://localhost:8082`)
   4. `gateway-service` (`http://localhost:9999`)
   5. `bank-ai-agent` (`http://localhost:8080`)

---

## 🔌 Fonctionnalités & Endpoints

### 1. Requêtes via l'API Gateway (`http://localhost:9999`)
* **Liste des clients :** `GET http://localhost:9999/CUSTOMER-SERVICE/customers`
* **Liste des comptes :** `GET http://localhost:9999/BANKACCOUNT-SERVICE/bankAccounts`
* **Interroger l'Agent IA (REST) :** `GET http://localhost:9999/BANK-AI-AGENT/chat?query=Liste des clients`

### 2. Outils MCP exposés (`@McpTool`)
* **`customer-service` (`http://localhost:8081/mcp`) :** `getAllCustomers`, `findCustomerById`, `saveCustomer`
* **`bankAccount-service` (`http://localhost:8082/mcp`) :** `getAllBankAccounts`, `getBankAccountById`, `saveBankAccount`

### 3. Interfaces Swagger UI
* **Customer Service :** `http://localhost:8081/swagger-ui.html`
* **BankAccount Service :** `http://localhost:8082/swagger-ui.html`
* **Bank AI Agent :** `http://localhost:8080/swagger-ui.html`

---

## 📸 Démonstration & Screenshots

### 1. Documentation & Tests Swagger UI (`SWAGGER/`)

<details>
<summary><b>Voir les opérations Customer-Service sur Swagger UI</b></summary>

#### Lister tous les clients
![Listing All Customers](./screenshots/SWAGGER/ListingAllCustomers.png)

#### Consulter un client par ID
![Customer By ID](./screenshots/SWAGGER/CustoemrById.png)

#### Créer un nouveau client
![New Customer](./screenshots/SWAGGER/NewCustomer.png)

#### Mettre à jour un client
![Customers Update](./screenshots/SWAGGER/CustomersUpdate.png)

#### Supprimer un client
![Delete Customer](./screenshots/SWAGGER/DeleteCustomer.png)

</details>

<details>
<summary><b>Voir les opérations BankAccount-Service & Transactions sur Swagger UI</b></summary>

#### Lister tous les comptes bancaires
![Bank Accounts Display](./screenshots/SWAGGER/BankAccountsDiplay.png)

#### Consulter un compte par ID
![Bank Account By ID](./screenshots/SWAGGER/BankAccountById.png)

#### Créer un compte bancaire
![Bank Account Creation](./screenshots/SWAGGER/BankAccountCreation.png)

#### Lister toutes les transactions
![Transactions Display All](./screenshots/SWAGGER/TransactionsDisplayAll.png)

#### Consulter les transactions par compte
![Transaction By Account](./screenshots/SWAGGER/TransactionByAccount.png)

</details>

---

### 2. Tests d'API avec Postman (`POSTMAN/`)

<details>
<summary><b>Voir les tests Postman des micro-services</b></summary>

#### Customer Service (`customer-service`)
![Postman Customer Service](./screenshots/POSTMAN/CustomerService.png)

#### BankAccount Service (`bankAccount-service`)
![Postman BankAccount Service](./screenshots/POSTMAN/BankAccountService.png)

</details>

---

### 3. Serveurs MCP & Agent IA Multi-Canaux (`AI-BOT/`)

#### Outils MCP exposés par `customer-service`
![Customer MCP Tools](./screenshots/AI-BOT/customers-tools.png)

#### Outils MCP exposés par `bankAccount-service`
![Accounts MCP Tools](./screenshots/AI-BOT/acounts-tools.png)

#### Interaction via Telegram Bot
![Telegram Bot](./screenshots/AI-BOT/telegram-bot.png)

#### Interaction via Discord Bot
![Discord Bot](./screenshots/AI-BOT/discord-bot.png)

---

## 📄 License

This repository was created for academic coursework and practical labs in **Distributed & Agentic Systems**.