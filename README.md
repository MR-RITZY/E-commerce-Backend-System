# 🛒 E-Commerce Backend

A foundational e-commerce backend system built with **Spring Boot** and **Spring Data JPA**.

This project currently focuses on designing and implementing the **core domain entities** for an online shopping system, including users, products, categories, carts, and orders. Business logic and security layers (Spring Security) are planned for future implementation.

---

## 📦 Current Implementation

The project defines the following domain models:

* **User**
* **Product**
* **Category**
* **Cart & CartItem**
* **Order & OrderItem**
* **Address (Embeddable)**
* **OrderStatus & PaymentMethod Enums**

Key design features:

* Proper relational mapping using JPA annotations
* Bidirectional relationships where necessary
* Use of `@MappedSuperclass` for shared item logic
* Auditing support (`@CreatedDate`, `@LastModifiedDate`)
* Monetary values handled using `BigDecimal`
* Enum persistence using `EnumType.STRING`

---

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Data JPA (Hibernate)
* Lombok
* Jakarta Persistence API

---

## 🚧 Planned Improvements

* Spring Security integration (authentication & authorization)
* Service layer with core business logic
* Cart-to-Order checkout flow
* Transaction management
* DTO layer and validation
* Payment processing simulation
* REST controllers
* Database indexing & optimization

---

## 🎯 Project Goal

To build a production-ready, extensible e-commerce backend system with clean domain modeling and scalable architecture.

---

## 📌 Status

🟡 Entity layer completed
🔜 Business logic and security implementation in progress