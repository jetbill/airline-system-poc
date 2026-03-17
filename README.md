# ✈️ Flight Reservation System - Event-Driven Microservices

Prueba de concepto (POC) de un sistema de reservas de aerolínea de nivel empresarial. Construido con **Arquitectura Hexagonal (Puertos y Adaptadores)** y comunicación asíncrona mediante **Apache Kafka**.



## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 21
* **Framework Core:** Spring Boot 3.5
* **Cloud & Mensajería:** Spring Cloud Stream 2025 + Apache Kafka (KRaft)
* **Construcción:** Gradle 8 (Kotlin DSL)
* **Persistencia:** PostgreSQL (Base de datos por microservicio) + Spring Data JPA
* **Seguridad:** Spring Security + JWT (JSON Web Tokens)
* **Documentación:** SpringDoc OpenAPI 3 (Swagger UI)
* **Testing:** JUnit 5 + Testcontainers (Pruebas de integración E2E)
* **Infraestructura:** Docker & Docker Compose

---

## 🏗️ Arquitectura del Sistema

El proyecto se divide en dos microservicios totalmente desacoplados:

1. **`flight-reservation-service` (Productor):** * Expone una API REST protegida con JWT.
    * Valida y crea la reserva del vuelo en su propia base de datos PostgreSQL.
    * Publica un evento `ReservationCreated` en el tópico `flight-reservations` de Kafka.

2. **`order-processing-service` (Consumidor):**
    * Escucha asíncronamente el tópico de Kafka.
    * Al recibir un evento, procesa el pago/orden automáticamente.
    * Guarda el estado de la orden en su propia base de datos PostgreSQL independiente.

Ambos servicios implementan **Arquitectura Hexagonal** y principios **SOLID**, manteniendo el dominio de negocio (Core) completamente aislado de los frameworks e infraestructura.

---

## 🚀 Guía de Ejecución Local

### 1. Requisitos Previos
* Java 21 instalado.
* Docker y Docker Compose instalados y corriendo.
* IDE compatible con Gradle (IntelliJ IDEA, VS Code, Eclipse).

### 2. Levantar la Infraestructura (Bases de Datos y Kafka)
Entra al directorio docker desde una terminal y ejecuta el comando:
```bash
docker-compose up -d
```

### 3. importa el directorio airline-system a tu IDE de preferencia y ejecuta ambos proyectos.