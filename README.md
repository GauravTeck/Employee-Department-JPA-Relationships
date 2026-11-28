# Employee Department Management System

A Spring Boot application demonstrating relational database mapping using Spring Data JPA and Hibernate. This project implements One-to-Many and Many-to-One relationships between Employee and Department entities with MySQL database integration.

## Project Overview

The project demonstrates how two entities can be connected using JPA relationships and how relational data can be managed through REST APIs.

## Features

- One-to-Many relationship between Department and Employee.
- Many-to-One relationship between Employee and Department.
- Foreign key mapping using `@JoinColumn`.
- Spring Data JPA repository integration.
- Hibernate ORM for database operations.
- Separate Controller, Service, and Repository layers.
- Constructor-based Dependency Injection.
- Custom ResourceNotFoundException.
- Employee CRUD REST APIs.
- Department Create, Read, and Delete operations.
- MySQL database integration.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- MySQL
- Maven
- REST APIs
- Postman
- IntelliJ IDEA

## Entity Relationships

### 1. Department – One-to-Many

One Department can have multiple Employees.

Implemented using:

`@OneToMany(mappedBy = "department")`

### 2. Employee – Many-to-One

Multiple Employees can belong to one Department.

Implemented using:

`@ManyToOne`

`@JoinColumn(name = "department_id")`

The `department_id` column establishes the foreign key relationship in the Employee table.

## Project Structure

```text
src/main/java/org/cfs/relationshipjpatable/
│
├── controller/
│   ├── DepartmentController.java
│   └── EmployeeController.java
│
├── entity/
│   ├── Department.java
│   └── Employee.java
│
├── exception/
│   └── ResourceNotFoundException.java
│
├── repository/
│   ├── DepartmentRepository.java
│   └── EmployeeRepository.java
│
├── service/
│   ├── DepartmentService.java
│   ├── DepartmentServiceImpl.java
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
│
└── RelationshipJpaTableApplication.java
```

## REST API Endpoints

### Department APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/department` | Create Department |
| GET | `/department` | Get All Departments |
| GET | `/department/{id}` | Get Department By ID |
| DELETE | `/department/{id}` | Delete Department |

### Employee APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees/department/{departmentId}` | Create Employee |
| GET | `/employees` | Get All Employees |
| GET | `/employees/{id}` | Get Employee By ID |
| PUT | `/employees/{id}` | Update Employee |
| DELETE | `/employees/{id}` | Delete Employee |

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE jpa_rel_emp;
```

Configure your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jpa_rel_emp
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8086
```

## Testing

All REST APIs can be tested using Postman.

## Learning Objectives

- Understanding JPA entity relationships.
- Implementing One-to-Many and Many-to-One mappings.
- Understanding foreign key relationships.
- Working with Spring Data JPA repositories.
- Implementing layered architecture in Spring Boot.
- Performing database operations through REST APIs.

## Author

**GauravTeck**

GitHub: https://github.com/GauravTeck

---

*This project was developed as part of my Java Backend Development learning journey.*
