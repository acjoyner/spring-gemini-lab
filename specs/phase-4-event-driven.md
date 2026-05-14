# Phase 4 Specification: Event-Driven Architecture (RabbitMQ & Kafka)

## 1. Goal
Introduce asynchronous communication to the ecosystem to support background processing, auditing, and decoupled scaling.

## 2. Infrastructure (Docker)
We will add two message brokers to `docker-compose.yml`:

### RabbitMQ
- **Image:** `rabbitmq:3-management`
- **Ports:** 
    - `5672` (Messaging)
    - `15672` (Management UI)
- **Role:** Reliable task-oriented messaging. Used for discrete actions like "Archive Chat" or "Trigger Notification".

### Kafka
- **Image:** `bitnami/kafka:latest` (KRaft mode for simplicity, no separate Zookeeper required).
- **Ports:** `9092`
- **Role:** High-throughput event streaming. Used for telemetry and auditing (e.g., streaming every chat interaction to an `ai-chat-events` topic).

## 3. Integration (Chat Service)
The `chat-service` will be updated to act as a producer for both brokers.

### Dependencies
- `spring-boot-starter-amqp` (RabbitMQ)
- `spring-boot-starter-kafka` (Kafka)

### Event Model
- `ChatMessageEvent`: A JSON object containing `id`, `prompt`, `response`, and `timestamp`.

### Producer Logic
- Upon successful AI response generation:
    1.  Publish `ChatMessageEvent` to RabbitMQ queue `q.chat.archive`.
    2.  Publish `ChatMessageEvent` to Kafka topic `t.chat.telemetry`.

## 4. Configuration (Config Server)
Connection strings and broker-specific settings will be moved to `chat-service.yml` in the Config Server.

## 5. Tasks
- [ ] Update `docker-compose.yml` with RabbitMQ and Kafka services.
- [ ] Add RabbitMQ and Kafka dependencies to `chat-service/pom.xml`.
- [ ] Define `ChatMessageEvent` DTO in `chat-service`.
- [ ] Create `EventProducer` service in `chat-service` to handle publishing logic.
- [ ] Update `ChatService` to trigger the `EventProducer`.
- [ ] Update `config-server` with RabbitMQ and Kafka properties.
- [ ] Verify message delivery via RabbitMQ Management UI and Kafka CLI.
