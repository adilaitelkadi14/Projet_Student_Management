# Jakarta EE Classroom Starter

Minimal starter for a Jakarta EE servlet app that runs the same on Windows, macOS, and Linux with Docker and VS Code Dev Containers.

## Prerequisites

- Docker Desktop or Docker Engine
- Visual Studio Code
- Dev Containers extension for VS Code

You do not need a local Java, Maven, or WildFly installation.

## Open In VS Code

1. Open this folder in VS Code.
2. Install the Dev Containers extension if it is not already installed.
3. Run **Dev Containers: Reopen in Container**.

VS Code will start the dev container with JDK 21 and Maven, plus the WildFly runtime container.

## Build

Run this inside the dev container terminal:

```bash
mvn clean package
```

This creates `target/ROOT.war`, which the WildFly container deploys.
The sample is a plain Jakarta Servlet at `GET /api/hello`.

## Start WildFly

From the project root:

```bash
docker compose up -d
```

WildFly is exposed on port `8080`.

## Test

After the app is built and WildFly is running:

```bash
curl http://localhost:8080/api/hello
```

Expected response:

```text
Hello from Jakarta EE
```

## Stop

```bash
docker compose down
```
