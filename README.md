# 📦 Inventory & Order Management – Spring Boot (H2 Database)

A simple yet production-structured backend application for managing **Items**, **Inventories**, and **Orders**, built using **Spring Boot**, **H2 DB**, and **JUnit**.

This project follows a clean architecture approach and demonstrates business logic commonly used in real microservices, especially for transactional systems such as financial and e-commerce applications.

---

## 🚀 Features

### ✅ Item Management
- Create, update, delete items
- Track stock & price
- Validation for mandatory fields

### ✅ Inventory Movement
- Add stock (Top Up / `T`)
- Reduce stock (Withdraw / `W`)
- Prevent withdrawal if stock is insufficient
- Audit tracking (time-based)

### ✅ Order Processing
- Validate stock before placing order
- Deduct stock upon order creation
- Store snapshot `priceAtOrder`
- Auto-generate unique order number (`O1`, `O2`, ...)

### ✅ H2 In-Memory Database
- Zero setup
- Auto schema update
- H2 console available at `/h2-console`

### ✅ Global Exception Handling
- Standardized error response format
- Handles validation errors, not found, insufficient stock

### ✅ JUnit Unit Tests
- Service layer unit tests with Mockito
- Repository layer tests using H2 + @DataJpaTest
- Covers business rules (T/W logic, insufficient stock, order deduction)

---

## 🛠️ Tech Stack

| Layer | Technology |
|------|------------|
| Backend Framework | Spring Boot 3 |
| Database | H2 In-Memory DB |
| ORM | Spring Data JPA |
| Validation | Jakarta Validation |
| Testing | JUnit 5, Mockito |
| Build Tool | Maven |
| API Testing | Postman Collection |

---
## ⚙️ How to Run

### 1. Clone the project
```bash
git clone https://github.com/yourname/springboot-inventory-order.git
cd springboot-inventory-order
mvn spring-boot:run
