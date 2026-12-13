# Platform Web

A shared library containing reusable web-related components and configurations for Spring Boot applications.

## Responsibilities

- Common API response structures.
- Global exception handling.
- Shared HTTP-related utilities.
- Reusable web configurations.

## Module Information

| Property | Value |
|---|---|
| Artifact ID | `platform-web` |
| Packaging | JAR |
| Language | Java 21 |

## Dependencies

- `platform-common`
- Spring Boot Web

## Usage

Add the following dependency to a consuming application:

```xml
<dependency>
    <groupId>com.nishul</groupId>
    <artifactId>platform-web</artifactId>
    <version>${project.version}</version>
</dependency>
```

## Build

From the repository root:

```bash
./mvnw -pl platform-web -am clean install
```

## Guidelines

Keep shared web functionality reusable and avoid introducing application-specific business logic.