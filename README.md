# Employee Management Testing API

A production-style Spring Boot REST API for managing employees, built to demonstrate software quality through unit testing, mocking, logging, and coverage reporting.

## Overview

This project provides CRUD endpoints for employee records with:
- DTO-based request/response handling
- Bean Validation
- Layered architecture
- SLF4J/Logback logging
- JUnit 5 and Mockito service tests
- JaCoCo coverage reports

## Technology Stack

- Java 21
- Spring Boot 3.3.2
- Spring Web
- Spring Data JPA
- Validation
- Lombok
- H2 Database
- JUnit 5
- Mockito
- Spring Boot Test
- SLF4J / Logback
- JaCoCo

## Project Structure

```text
src/
  main/
    java/com/example/employeemanagement/
      controller/
      service/
      service/impl/
      repository/
      entity/
      dto/
      exception/
      EmployeeManagementApplication.java
    resources/
      application.properties
      logback-spring.xml
  test/
    java/com/example/employeemanagement/service/impl/
      EmployeeServiceImplTest.java
```

## How to Run

1. Build the project:
   ```bash
   mvn clean install
   ```
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```
3. Access the API at:
   ```text
   http://localhost:8080/api/employees
   ```

## How to Run Tests

```bash
mvn test
```

## How to Generate Coverage Report

```bash
mvn verify
```

Coverage reports are generated in:
- target/surefire-reports
- target/site/jacoco

## Logging

The service layer uses SLF4J with Logback for structured logging. It records:
- INFO for create/update/delete operations
- WARN for missing resources
- ERROR for unexpected failures

## Testing Strategy

The service layer is tested with JUnit 5 and Mockito. Tests cover:
- createEmployee()
- getEmployeeById()
- getAllEmployees()
- updateEmployee()
- deleteEmployee()
- employeeNotFound()

Repository interactions are verified using Mockito, and failure cases assert that ResourceNotFoundException is thrown correctly.
