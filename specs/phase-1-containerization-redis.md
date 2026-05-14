# Phase 1 Specification: Containerization & Redis Caching

## 1. Goal
Stabilize the development environment by orchestrating dependencies (MySQL, Redis) and implement a caching layer for AI-generated responses to improve performance and reduce API costs.

## 2. Infrastructure (Docker)
We will use Docker Compose to manage three services:
- **db:** MySQL 8.0 instance.
- **redis:** Redis 7.0 instance for caching.
- **app:** The Spring Boot application.

### Dockerfile (app)
- Base image: `eclipse-temurin:17-jdk-alpine`
- Build stage: (Optional for now, we can use the pre-built JAR or a multi-stage build)
- Runtime: Copy the JAR and run with `java -jar`.

### docker-compose.yml
- Network: `spring-net`
- Volumes: 
    - Persistent volume for MySQL (`mysql_data`).
    - Persistent volume for Redis (`redis_data`).
- Environment Variables:
    - `SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/lab_db`
    - `SPRING_DATA_REDIS_HOST=redis`
    - `GOOGLE_GENAI_API_KEY` (passed from host)

## 3. Redis Caching Strategy
- **Target:** The `ChatController.generate` method.
- **Key:** `ai:gen:{message}`
- **TTL:** 1 hour (default).
- **Behavior:** 
    - Check Redis first.
    - If cache miss: Call Gemini API, save to DB, save to Redis.
    - If cache hit: Return cached response, (optional) log the hit.

## 4. Tasks
- [ ] Create `Dockerfile` for the Spring Boot application.
- [ ] Create `docker-compose.yml` with MySQL, Redis, and App services.
- [ ] Add Redis dependencies to `pom.xml`.
- [ ] Update `application.yml` with Redis and dynamic Docker configuration.
- [ ] Implement `@Cacheable` or manual `RedisTemplate` logic in `ChatController`.
- [ ] Verify connectivity and caching via `docker-compose up`.
