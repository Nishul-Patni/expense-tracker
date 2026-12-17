# Expense Tracker

An Expense Tracke made by Nishul who is really bad with his expenses (really dumb). This project is a multi-module Spring Boot monorepo built using Java and Maven.

## Overview

This repository contains multiple Spring Boot applications and shared libraries managed through a single Maven parent project.

### Modules

| Module | Description |
|---|---|
| `platform-common` | Shared utilities, exceptions, and common abstractions. |
| `platform-web` | Shared web components and HTTP-related configurations. |
| `test-service` | Just a test service for scafolding the project, I will remove it later.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Apache Maven
- Maven Wrapper

## Prerequisites

- JDK 21
- Git

Maven installation is not required because the project uses Maven Wrapper.

## Getting Started

Clone the repository:

```bash
git clone <repository-url>
cd enterprise-platform
```

Build all modules:

**Linux/macOS**
```bash
./mvnw clean install
```

**Windows**
```powershell
.\mvnw.cmd clean install
```

## Running Applications

Run an individual service using Maven:

```bash
./mvnw -pl test-service spring-boot:run
```

Or run the packaged application:

```bash
java -jar test-service/target/test-service-1.0.0-SNAPSHOT.jar
```

## Configuration Management

Each microservice maintains its own Spring Boot configuration.

The `application.yml` file is committed to Git and contains non-secret configuration and environment-variable references.

Example: `test-service/src/main/resources/application.yml`

```yaml
spring:
  application:
    name: test-service
  datasource:
    url: ${DB_URL}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}

server:
  port: ${SERVER_PORT:8081}
```

### Local environment files

Local environment-specific values are stored centrally under `application-config/local/`.

```text
application-config/
└── local/
    ├── test-service.env
    ├── another-test-service.env
    └── yet-another-service.env
```

Example: `customer-service.env`

```properties
DB_URL=jdbc:postgresql://localhost:5432/service_db
DB_USERNAME=some_user
DB_PASSWORD=your_local_password
SERVER_PORT=8081
```

Each service has its own environment file. Do not put all services' credentials in one shared file.

**Important:**
- Commit `application.yml`.
- Do not commit actual local `.env` files or secrets.
- Commit example files such as `customer-service.env.example` with placeholder values.
- Spring Boot does not automatically load `.env` files. The variables must be supplied to the application process.

## Development

Open the repository root in IntelliJ IDEA or VS Code.

Both IDEs support the Maven multi-module structure through the root `pom.xml`.

## Project Structure

```text
enterprise-platform/
├── platform-common/
├── platform-web/
├── test-service/
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Build Commands

| Command | Description |
|---|---|
| `./mvnw clean` | Clean build outputs |
| `./mvnw compile` | Compile all modules |
| `./mvnw package` | Package all modules |
| `./mvnw clean install` | Build and install all modules |
| `./mvnw clean verify` | Run the verification lifecycle |

## Adding a New Microservice or Spring Boot Project

The monorepo is designed to support adding new Spring Boot applications without changing the existing service structure.

Follow these steps whenever you need to introduce a new microservice.

### 1. Create a new Maven module

Create a new directory at the repository root.

For example, to add an `inventory-service`:

```text
enterprise-platform/
├── test-service/
├── expense-analyzer-service/
├── a-new-service/
└── pom.xml
```

### 2. Register the module in the root pom.xml

Add the new module to the root `pom.xml`:

```xml
<modules>
    <module>platform-common</module>
    <module>platform-web</module>
    <module>test-service</module>
    <module>expense-analyzer-service</module>
    <module>a-new-service</module>
</modules>
```
This makes Maven aware of the new module and includes it in root-level builds.

### 3. Create the service pom.xml

Create `a-new-service/pom.xml`.

The new service should inherit from the root parent POM and declare its required dependencies.

Example:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>com.nishul</groupId>
        <artifactId>expense-tracker</artifactId>
        <version>1.0.0-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>

    <artifactId>a-new-service</artifactId>

    <dependencies>
        <dependency>
            <groupId>com.nishul</groupId>
            <artifactId>platform-web</artifactId>
            <version>${project.version}</version>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>

</project>
```

Add other dependencies, such as database drivers or Spring Data starters, only when the service requires them.

### 4. Create the Spring Boot application class

Create the following package structure:

```text
inventory-service/
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── nishul/
        │            └── anew/
        │               └── ANewServiceApplication.java
        └── resources/
            └── application.yml
```

Application class:

```java
package com.acme.nishul.anew;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ANewServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            ANewApplication.class,
            args
        );
    }
}
```

### 5. Add service configuration

Create `a-new-service/src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: a-new-service

server:
  port: ${SERVER_PORT:8084}
```

Add the corresponding local environment file:

`application-config/local/a-new-service.env`

```properties
SERVER_PORT=8084
```

Keep this actual local environment file out of Git.

You can commit `a-new-service.env.example` with placeholder values instead.

## License

Internal project. All rights reserved.