# Phase 5 Specification: CI/CD Pipeline (GitHub Actions)

## 1. Goal
Automate the build and testing process for the microservices ecosystem to ensure that new changes do not break existing functionality.

## 2. CI/CD Tool
- **Platform:** GitHub Actions.
- **Workflow File:** `.github/workflows/maven-test.yml`.

## 3. Workflow Design

### Triggers
- `push` to `main` branch.
- `pull_request` to `main` branch.

### Jobs
A single `build-and-test` job running on `ubuntu-latest`.

### Steps
1.  **Checkout Code:** Uses `actions/checkout@v4`.
2.  **Set up JDK 17:** Uses `actions/setup-java@v4` with the `temurin` distribution.
3.  **Cache Maven dependencies:** Speeds up build times.
4.  **Build & Test Discovery Server:** `mvn -f discovery-server/pom.xml clean test`.
5.  **Build & Test Config Server:** `mvn -f config-server/pom.xml clean test`.
6.  **Build & Test Chat Service:** `mvn -f chat-service/pom.xml clean test`.

## 4. Future Enhancements
- **Docker Image Build:** Add a job to build and push Docker images to a registry (e.g., GitHub Packages or Docker Hub).
- **Frontend CI:** Add a job to lint and test the React application.
- **Deployment:** Add CD steps to deploy the orchestrated stack to a cloud provider (e.g., AWS, Azure, or GCP).

## 5. Tasks
- [ ] Create the `.github/workflows/` directory.
- [ ] Implement the `maven-test.yml` workflow file.
- [ ] Verify the workflow syntax.
