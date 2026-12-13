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

## License

Internal project. All rights reserved.