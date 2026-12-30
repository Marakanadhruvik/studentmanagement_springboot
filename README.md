# Student Management System

A CRUD student management web application built with Java, Spring Boot, Spring Data JPA, Thymeleaf, and MySQL.

## Features

- Add, view, update, and delete student records
- Server-rendered Thymeleaf pages
- MySQL persistence through Spring Data JPA
- Configurable application and database settings

## Requirements

- JDK 17
- MySQL 8 or compatible MySQL server
- A database named `studentdb`

## Configuration

The database settings are configured in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=*********
```

Replace the username and password with values for your local MySQL instance. Do not commit real database passwords.

## Run

From the project directory:

```powershell
.\gradlew.bat bootRun
```

Open `http://localhost:8086` in a browser.
