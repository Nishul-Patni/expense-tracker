# Platform Common

A shared Java library containing common utilities and abstractions used across the platform.

## Responsibilities

- Common utility classes.
- Shared technical exceptions.
- Common constants.
- Reusable abstractions and value objects.

## Module Information

| Property | Value |
|---|---|
| Artifact ID | `platform-common` |
| Packaging | JAR |
| Language | Java 21 |

## Usage

Add the following dependency to a consuming module:

```xml
<dependency>
    <groupId>com.nishul</groupId>
    <artifactId>platform-common</artifactId>
    <version>${project.version}</version>
</dependency>
```

## Build

From the repository root:

```bash
./mvnw -pl platform-common -am clean install
```

## Guidelines

Keep this module lightweight and independent of application-specific business logic.