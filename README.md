<div align="center">

# DevBase

**A full-stack web application for managing companies, projects, and competences**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.5-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-8.x-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6.x-6DB33F?style=for-the-badge&logo=spring&logoColor=white)

</div>

---

## Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [1. Clone the Repository](#1-clone-the-repository)
  - [2. Set Up the Database](#2-set-up-the-database)
  - [3. Configure the Application](#3-configure-the-application)
  - [4. Build and Run](#4-build-and-run)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Security](#security)
- [Authors](#authors)

---

## About the Project

DevBase is a company and project management platform built with Spring Boot and Thymeleaf. It provides a centralised interface for tracking companies, projects, employee competences, audit logs, and system notifications — all secured with role-based authentication.

---

## Features

| Feature | Description |
|---|---|
| **Company Management** | Create, view, edit, and delete companies with address information |
| **Project Management** | Track projects by type, status, and assigned company; manage full project lifecycle |
| **Competence Registry** | Categorize and manage employee skills and competences |
| **User Authentication** | Secure login system with Spring Security and session management |
| **Role-Based Access** | Granular access control based on user roles (Admin, User, etc.) |
| **Audit Log** | Full audit trail of all CREATE, UPDATE, and DELETE actions per entity |
| **Notifications** | In-app notification system for system events |
| **Reporting** | Generate and export reports by type |

---

## Architecture

DevBase follows a classic three-layer architecture:

```
┌──────────────────────────────────────────────┐
│              Presentation Layer               │
│   (Spring MVC Controllers + Thymeleaf views)  │
│  CompanyController │ ProjectController │ ...  │
└─────────────────────┬────────────────────────┘
                      │
┌─────────────────────▼────────────────────────┐
│               Business Layer                  │
│           (Service classes)                   │
│  CompanyService │ ProjectService │ AuthService │
└─────────────────────┬────────────────────────┘
                      │
┌─────────────────────▼────────────────────────┐
│            Data Access Layer                  │
│         (DAO interfaces + JDBC impls)         │
│  JdbcCompanyDAO │ JdbcProjectDAO │ ...        │
└─────────────────────┬────────────────────────┘
                      │
              ┌───────▼───────┐
              │  MySQL 8.x DB  │
              └───────────────┘
```

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.0.5 |
| View Engine | Thymeleaf 3.x |
| Security | Spring Security 6.x |
| Data Access | Raw JDBC (no ORM) |
| Database | MySQL 8.x |
| Build Tool | Gradle 8.x |
| Export | Apache POI 5.2.3 (Excel/XLSX) |

---

## Prerequisites

Before running the project, make sure you have the following installed:

- [Java 21+](https://adoptium.net/)
- [MySQL 8.x](https://dev.mysql.com/downloads/mysql/)
- [Gradle 8.x](https://gradle.org/install/) *(or use the included Gradle wrapper)*

---

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd DevBase-main
```

### 2. Set Up the Database

Connect to your MySQL instance and run the provided SQL scripts in order:

```bash
mysql -u root -p < devbase/src/main/resources/DevBaseDDL.sql
mysql -u root -p < devbase/src/main/resources/DevBaseDML.sql
```

This will:
- Drop and recreate the `DevBase` schema
- Create all tables (roles, companies, projects, competences, audit logs, etc.)
- Populate initial lookup/seed data

### 3. Configure the Application

Open `devbase/src/main/resources/application.properties` and update your database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/DevBase
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

# Session timeout (default 30 minutes)
server.servlet.session.timeout=30m
```

> **Note:** Never commit real credentials to version control. Consider using environment variables or a `.env`-based approach for production deployments.

### 4. Build and Run

Using the Gradle wrapper (no separate Gradle installation required):

```bash
cd devbase

# On macOS/Linux
./gradlew bootRun

# On Windows
gradlew.bat bootRun
```

The application will start at **http://localhost:8080**.

To build a standalone JAR:

```bash
./gradlew build
java -jar build/libs/devbase-0.0.1-SNAPSHOT.jar
```

---

## Project Structure

```
DevBase-main/
├── README.md
└── devbase/
    ├── build.gradle
    ├── gradlew / gradlew.bat
    └── src/
        ├── main/
        │   ├── java/rit/edu/devbase/
        │   │   ├── DevbaseApplication.java          # Entry point
        │   │   ├── presentation/                    # MVC Controllers
        │   │   │   ├── MainController.java
        │   │   │   ├── CompanyController.java
        │   │   │   ├── ProjectController.java
        │   │   │   ├── CompetenceController.java
        │   │   │   ├── ReportController.java
        │   │   │   ├── AuditLogController.java
        │   │   │   ├── NotificationController.java
        │   │   │   └── LoginController.java
        │   │   ├── BusinessLayer/                   # Service classes
        │   │   │   ├── AuthService.java
        │   │   │   ├── CompanyService.java
        │   │   │   ├── ProjectService.java
        │   │   │   └── ReportService.java
        │   │   ├── DataAccessLayer/                 # DAO interfaces + JDBC implementations
        │   │   │   ├── DataAccessObject/
        │   │   │   ├── jdbc/
        │   │   │   └── DatabaseConnectionManager.java
        │   │   ├── model/                           # Domain entities
        │   │   ├── security/                        # Spring Security config
        │   │   └── exception/                       # Custom exceptions
        │   └── resources/
        │       ├── application.properties
        │       ├── DevBaseDDL.sql                   # Schema definition
        │       ├── DevBaseDML.sql                   # Seed data
        │       └── templates/                       # Thymeleaf HTML templates
        │           ├── layout.html
        │           ├── index.html
        │           ├── login.html
        │           ├── companies.html
        │           ├── projects.html
        │           ├── competences.html
        │           ├── audit-logs.html
        │           ├── notifications.html
        │           └── reports.html
        └── test/
            └── java/rit/edu/devbase/
                └── DevbaseApplicationTests.java
```

---

## Database Schema

The schema is organized into three groups:

**Lookup / Reference Tables**
`role` · `zipcode` · `address_type` · `project_type` · `project_status` · `project_role` · `skill_category` · `report_type` · `audit_action` · `audit_entity`

**Core Business Entities**
`address` · `person` · `app_user` · `company` · `project` · `competence`

**Relational / Log Tables**
`company_competence` · `project_history` · `audit_log` · `report_log` · `notification`

Full DDL and seed data are available in:
- [`devbase/src/main/resources/DevBaseDDL.sql`](devbase/src/main/resources/DevBaseDDL.sql)
- [`devbase/src/main/resources/DevBaseDML.sql`](devbase/src/main/resources/DevBaseDML.sql)

---

## Security

- Authentication is handled by **Spring Security 6** with a custom `UserDetailsService`
- Passwords are hashed using **BCrypt** via `spring-security-crypto`
- Sessions expire after **30 minutes** of inactivity (configurable)
- Thymeleaf templates are integrated with the Spring Security dialect (`thymeleaf-extras-springsecurity6`) for conditional UI rendering based on user roles

---

## Authors

This project was developed by:

| Name | Role |
|---|---|
| **Marino Barić** | Developer |
| **Luka Antony Škifić** | Developer |
| **Eldin Grebović** | Developer |
| **Omar Gradaščević** | Developer |
