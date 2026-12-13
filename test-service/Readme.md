# Customer Service

A Spring Boot application just created for scafolding the app, will remove it later.

## Responsibilities

- nothing for now

## Dependencies

- `platform-web`
- Spring Boot Test

## Running Locally

From the repository root:

```bash
./mvnw -pl test-service -am spring-boot:run
```

## Health Endpoint

```http
GET http://localhost:8081/api/test/health
```

## Build

```bash
./mvnw -pl test-service -am clean package
```

## Configuration

Application configuration is maintained in:

```text
src/main/resources/application.yml
```