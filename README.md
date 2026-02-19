# 📚 Library Management System

---

## Overview

This is a production-oriented, console-based Library Management System implemented in Java.

The system demonstrates:

- Strong Object-Oriented Design
- SOLID Principles
- Factory Pattern
- Strategy Pattern
- Observer Pattern
- Multi-branch architecture
- Reservation queue (FIFO)
- Borrow limits via polymorphism
- Search & analytics

This project focuses on extensibility and clean design rather than persistence.

---

# Architecture

The system follows layered separation:

Presentation Layer → CLI (Main)  
Service Layer → LibraryService, BranchService, ReservationService  
Domain Layer → Book, Branch, Patron, Loan, Reservation  
Pattern Layer → Factory, Strategy, Observer

---

# SOLID Principles Applied

## Single Responsibility
Each class has one clear responsibility.

## Open/Closed
New patron types, book types, and recommendation strategies can be added without modifying existing code.

## Liskov Substitution
PremiumPatron and RegularPatron can substitute Patron safely.

## Interface Segregation
RecommendationStrategy and BookAvailabilityObserver are focused contracts.

## Dependency Inversion
Services depend on abstractions instead of concrete implementations.

---

# Design Patterns Used

## Factory Pattern
- BookFactory
- PatronFactory

## Strategy Pattern
- RecommendationStrategy
- AuthorBasedRecommendation
- PopularityBasedRecommendation

## Observer Pattern
- BookAvailabilityObserver
- NotificationService
- LoggingObserver

---

# Features

## Branch Management
- Add branches
- Transfer books between branches
- Independent inventory per branch

## Book Management
- Standard and Reference book types
- Track physical copies
- Reference books cannot be borrowed

## Patron Management
- Regular patrons (limit 3)
- Premium patrons (limit 5)

## Lending System
- Checkout validation
- Borrow limit enforcement
- Loan tracking

## Reservation System
- FIFO queue per ISBN per branch
- Automatic observer notification on availability

## Search & Analytics
- Search by title
- Search by author
- Most borrowed books analytics

---

# Class Diagram

The following UML diagram represents the system design:

![Class Diagram](docs/class-diagram.png)

---

# How To Run





run Main.java directly in IntelliJ.

---

#  Scalability

This design supports:

- Database integration (JPA / Hibernate)
- REST API exposure (Spring Boot)
- Fine calculation module
- Distributed event processing
- Role-based access control

---

# Project Structure

\`\`\`
com.library
├── model
├── service
├── factory
├── strategy
├── observer
└── Main.java
\`\`\`

---

