# Distributed Order Processing System

A microservices-based system designed to handle e-commerce orders asynchronously.

## Tech Stack
* **Java 17 / Spring Boot**
* **RabbitMQ** (Message Broker)
* **Docker & Docker Compose**
* **Postman / Thunder Client** (API Testing)

## Architecture
The system uses an event-driven approach where the **Order API** (Producer) accepts orders and offloads processing to the **Order Processor** (Consumer) via RabbitMQ to ensure high availability and scalability.