# Systèmes Distribués & Agentiques (Distributed & Agentic Systems)

A collection of practical labs and a full-scale distributed agentic systems project built with **Java**, **Spring Boot**, **Spring Cloud**, and **Spring AI (MCP & Ollama)**.

This repository documents the progression from a standalone microservice to a complete service-oriented microservices ecosystem integrated with autonomous AI agents via the **Model Context Protocol (MCP)**.

---

## 📂 Repository Contents

### 1. `Activité Pratique N°1 - Implémentation d'un micro-service`
* **Objective:** Build a foundational RESTful microservice using **Spring Boot**, **Spring Data JPA**, and a relational/in-memory database, exposing CRUD endpoints via **Spring Data REST** / REST controllers and documenting APIs with **OpenAPI (Swagger UI)**.

### 2. `Activité Pratique N°2 - Mise en oeuvre d'une architecture micro-services/ estore-app`
* **Objective:** Design and implement a multi-service e-commerce architecture (`estore-app`) following Spring Cloud patterns:
  * **Business Microservices:** `customer-service`, `inventory-service`, and `billing-service` communicating synchronously via **OpenFeign**.
  * **Service Discovery:** Centralized registry using **Netflix Eureka**.
  * **API Gateway:** Dynamic routing and load balancing using **Spring Cloud Gateway**.
  * **Centralized Configuration:** Externalized properties managed by **Spring Cloud Config Server**.

### 3. `Projet - Systèmes Distribués Agentiques`
* **Objective:** Extend the distributed microservices architecture into an **Agentic AI System**:
  * **AI Agent Microservice (`store-ai-agent`):** Powered by **Spring AI** and local LLMs via **Ollama** (`llama3.2:latest`).
  * **Model Context Protocol (MCP):** Exposes business microservice capabilities as `@McpTool` endpoints and connects the AI agent as an MCP client to query customers, inventory, and billing dynamically.
  * **Multi-Channel Bot Integration:** Connects the agent to external messaging platforms (**Telegram Bot** & **Discord**) alongside web/REST interfaces.

---

## 🛠 Tech Stack

* **Language:** Java 21
* **Core Frameworks:** Spring Boot, Spring Cloud (Eureka, Gateway, Config, OpenFeign)
* **AI & Agentic Tooling:** Spring AI, Ollama (`llama3.2:latest`), Model Context Protocol (MCP)
* **Persistence:** Spring Data JPA, H2 / PostgreSQL / MySQL
* **Messaging & Bots:** TelegramBots API, Discord JDA
* **API Documentation & Testing:** Springdoc OpenAPI (Swagger UI), Postman, MCP Inspector

---
## 📄 License

This repository was created for academic coursework and practical labs in **Distributed & Agentic Systems**.