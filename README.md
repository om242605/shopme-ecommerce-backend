# ⚡ ShopMe - Premium Full-Stack E-Commerce Solution

ShopMe is a robust, production-ready Full-Stack E-Commerce MVP architecture engineered using **Spring Boot (Java Backend)** and **Vanilla HTML5/CSS3/JavaScript (Frontend)**. The system handles secure token-based user contexts, multi-item dynamic cart management, and asynchronous operational workflow states.

## 🚀 Core Architectural Features
* **Secure Enterprise Context:** Implements JWT (JSON Web Tokens) with cryptographically secure password hashing for modular user sessions.
* **Dynamic Cart Management Matrix:** Real-time state management allowing synchronized items handling with dynamic path routing endpoints (`/api/cart/{userId}/add`).
* **Advanced Order Processing:** Structured database mapping for placement, status tracking (`PENDING`, `SHIPPED`, `DELIVERED`), and safe asynchronous transactional rollback controls for **Order Cancellation**.
* **Glassmorphism UI Framework:** High-contrast responsive layout built with clean responsive Bootstrap 5 and modern aesthetic variables.

## 🛠️ Tech Stack & Dependencies
* **Backend Framework:** Spring Boot 3.x, Spring Security, Spring Data JPA
* **Database Layer:** MySQL / H2 Relational Database Engine
* **Build Automation:** Apache Maven 3.x
* **Frontend Controller:** Vanilla JavaScript (Fetch API Stream), Bootstrap 5, Poppins Typography

## 📦 Project Structure
```text
shopme-backend/
├── src/
│   ├── main/
│   │   ├── java/com/shopme/ecommerce/
│   │   │   ├── controller/      # REST API Controllers (User, Product, Cart, Order)
│   │   │   ├── entity/          # JPA Relational Entity Models
│   │   │   ├── repository/      # Spring Data JPA Repositories
│   │   │   └── service/         # Business Logic Implementations
│   │   └── resources/
│   │       ├── static/          # Core Client UI Layouts (shop, cart, orders, profile)
│   │       └── application.properties
└── pom.xml
