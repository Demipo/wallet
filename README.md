# Wallet Service

A simple **wallet backend service** that supports wallet creation, credit/debit operations, and atomic transfers between wallets with **idempotency guarantees**.

This project is intentionally small but designed with **real-world FinTech principles** in mind.

---

## ✨ Features

* Create wallets
* Credit or debit a wallet
* Atomic transfer between wallets
* Idempotent transaction handling
* Prevents negative balances
* Money stored in **minor units** (no floating-point errors)
* GL wallet bootstrapped on application startup

---

## 🛠 Tech Stack

* Java 17+
* Spring Boot 4.0.0
* Spring Data JPA
* Hibernate Validator
* SQL Database (PostgreSQL)

---

## 🔐 Idempotency Design

* Every write operation requires an **Idempotency-Key**
* Duplicate requests with the same key are **ignored safely**
* Enforced via:

  * Application check
  * Database unique constraint

This guarantees:

* Safe retries
* No double debits
* Exactly-once semantics per key

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/Demipo/wallet.git
cd wallet
```

### 2️⃣ Run the Application

```bash
./mvnw spring-boot:run
```

Application starts on:

```
http://localhost:8099
```

Application Swagger UI on:

```
http://localhost:8099/swagger-ui/index.html/
```

---

## 🧩 GL Wallet Bootstrapping

* A **GL (General Ledger) wallet** is automatically created at application startup
* Implemented using `CommandLineRunner`
* Enforced by a **database unique constraint** to prevent duplicates

---

## ⚠️ Design Notes

* All monetary values are stored as **long** in minor units
* Transfers are fully **atomic** using `@Transactional`
* Database is the final source of truth

---

## 🧠 Future Improvements

* Optimistic locking (`@Version`)
* Message queue support (Kafka/RabbitMQ)

---

## 👨‍💻 Author Notes

This project is designed to reflect **real-world backend engineering practices**, especially for **FinTech and payment systems**, while remaining easy to understand and extend.

---

## 📄 License

Apache License 2.0
