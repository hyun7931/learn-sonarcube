# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./gradlew build

# Run tests
./gradlew test

# Run a single test class
./gradlew test --tests "sonarcube.dev.learn_sonarcube.LearnSonarcubeApplicationTests"

# Run the application
./gradlew bootRun

# Run SonarQube analysis (requires SonarQube running at localhost:9000)
./gradlew sonar -Dsonar.token=<YOUR_TOKEN>
# Or using the properties file (after updating sonar-porject.properties with a real token):
./gradlew sonar
```

## SonarQube Setup

The project is configured for SonarQube analysis via `sonar-porject.properties` (note: filename is intentionally misspelled). Before running analysis:
1. Start a local SonarQube instance at `http://localhost:9000`
2. Replace `YOUR_SONARQUBE_TOKEN` in `sonar-porject.properties` with a real token

## Architecture

This is a Spring Boot 4.0.x / Java 17 project intentionally written with bad code to demonstrate SonarQube issue detection. The package name is `sonarcube.dev.learn_sonarcube` (underscore, not hyphen — the original hyphenated name was invalid).

**Layer structure** (flat, no sub-packages):
- `UserController` — REST endpoints (`/users`): contains intentional security vulnerabilities (hardcoded password, SQL injection risk, password logged to stdout)
- `UserService` — business logic: contains intentional bugs (always returns null, empty catch blocks, duplicate methods)
- `UserRepository` — in-memory `List<String>` store (no real DB/JPA used despite the dependency)
- `PasswordUtil` — crypto utility: contains intentional vulnerabilities (MD5, hardcoded credentials, unclosed `FileWriter`)

The code deliberately contains SonarQube-detectable issues: hardcoded credentials, SQL injection, NPE, weak cryptography (MD5), resource leaks, unused variables, empty catch blocks, and duplicate code — for learning/demonstration purposes. Do not "fix" these unless explicitly asked to demonstrate a corrected version.
