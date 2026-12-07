# ProjektRestaurant — Restaurant Management System

A full-stack web application built with **Spring Boot**, **Thymeleaf**, **Spring Data JPA**, and **MySQL** for managing day-to-day restaurant operations, including customers, dining tables, menu items, kitchen & floor staff, customer orders, order assignments, and billing.

---

## Key Features

- **End-to-End CRUD Management:** Complete web interface for managing `Customers`, `Tables`, `Menu Items`, `Chefs`, `Servers`, `Orders`, `Order Lines`, `Bills`, and `Order Assignments`.
- **Relational Data Model:** Full JPA/Hibernate entity mapping supporting `@ManyToOne`, `@OneToOne`, and `@ManyToMany` relationships (`order_menu_items` join table) with automatic schema generation.
- **Multi-Profile Persistence Architecture:** Switch seamlessly between three storage backends via Spring Profiles without changing application logic:
  - `memory`: Fast, thread-safe in-memory storage (`ConcurrentHashMap`) ideal for quick testing and demos.
  - `file`: Local JSON file persistence (`Jackson` + `JavaTimeModule`) stored in `src/main/resources/data`.
  - `mysql`: Production-ready relational persistence using **Spring Data JPA**, **Hibernate**, and **MySQL 8.0** via Docker Compose.
- **Validation & Centralized Error Handling:**
  - Field-level constraints using Jakarta Bean Validation (`@NotBlank`, `@Email`, `@Min`, `@Positive`, `@Past`).
  - Domain business rules enforcement (e.g., preventing duplicate table numbers, preventing multiple bills for the same order, enforcing non-empty orders).
  - Global exception handling (`@ControllerAdvice`) rendering clean user-facing error views.
- **Automatic Data Seeding:** Built-in `CommandLineRunner` initializer that populates sample records across all entities when starting with an empty data store.

---

## Tech Stack

- **Backend:** Java 17+, Spring Boot 3, Spring MVC, Spring Data JPA, Hibernate, Jakarta Validation
- **Frontend:** Thymeleaf, Bootstrap 5
- **Serialization:** Jackson (`jackson-datatype-jsr310`)
- **Database & Infrastructure:** MySQL 8.0, Docker & Docker Compose
- **Build Tool:** Maven

---

## Project Structure

```text
├── docker-compose.yml
├── pom.xml
└── src/main/
    ├── java/com/example/restaurantmanagement/
    │   ├── config/          # Profile-based repository beans & sample data seeding
    │   ├── controller/      # Spring MVC web controllers
    │   ├── exception/       # Custom exceptions & global @ControllerAdvice handler
    │   ├── model/           # JPA entities, enums, and domain models
    │   ├── repository/      # Generic IRepository, InMemory, InFile (JSON), and JPA adapters
    │   └── service/         # Business logic and domain validation layer
    └── resources/
        ├── application.properties
        ├── application-file.properties
        ├── application-memory.properties
        ├── application-mysql.properties
        └── templates/       # Thymeleaf HTML views
```

---

## Getting Started

### Prerequisites

- **JDK 17** or newer
- **Maven 3.8+**
- **Docker & Docker Compose** (required only when running with the `mysql` profile)

### 1. Clone the Repository

```bash
git clone https://github.com/bobocodeaza/ProjektRestaurant.git
cd ProjektRestaurant
```

### 2. Choose a Persistence Profile

Configure the active profile in `RestaurantManagement/RestaurantManagement/src/main/resources/application.properties`:

```properties
spring.profiles.active=file
```

#### Option A: JSON File Storage (`file`)
No external database setup required. On startup, JSON files are automatically created and populated inside `src/main/resources/data`.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=file
```

#### Option B: In-Memory Storage (`memory`)
Runs completely in RAM and resets to the initial dataset on every restart.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=memory
```

#### Option C: MySQL Database (`mysql`)
1. Start the MySQL 8.0 container using Docker Compose:
   ```bash
   docker compose up -d
   ```
2. Run the application with the `mysql` profile:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=mysql
   ```

Default MySQL connection settings (defined in `application-mysql.properties`):
- **Host / Port:** `localhost:3306`
- **Database:** `restaurant_db`
- **Username / Password:** `root` / `root`

### 3. Access the Application

Open your browser and navigate to:

```text
http://localhost:8080
```

---

## Web Routes Overview

| Module | Base URL | Description |
| :--- | :--- | :--- |
| **Dashboard** | `/` | Overview and active persistence profile indicator |
| **Customers** | `/customers` | Manage customer profiles and contact details |
| **Tables** | `/tables` | Manage dining tables, seating capacity, and occupancy |
| **Menu Items** | `/menu-items` | Manage dishes, categories, descriptions, and pricing |
| **Chefs** | `/chefs` | Manage kitchen staff, specialties, and experience |
| **Servers** | `/servers` | Manage floor staff, shifts, and hourly rates |
| **Orders** | `/orders` | Create and track customer orders with automatic total calculation |
| **Order Lines** | `/order-lines` | Manage item quantities per order line |
| **Bills** | `/bills` | Generate and track invoices and payment methods |
| **Assignments** | `/order-assignments` | Assign orders to specific chefs and servers |