# AI Chat Lab: System Endpoints

This document provides a quick reference for all the services running in the orchestrated microservices ecosystem.

## 🌐 User Interfaces
| Service | URL | Description |
| :--- | :--- | :--- |
| **Frontend** | [http://localhost:3000](http://localhost:3000) | Main React chat application. |
| **Eureka Dashboard** | [http://localhost:8761](http://localhost:8761) | Service Registry status and health. |
| **RabbitMQ Management** | [http://localhost:15672](http://localhost:15672) | Queue monitoring (User: `user`, Pass: `password`). |

## ⚙️ Infrastructure & Configuration
| Service | URL | Description |
| :--- | :--- | :--- |
| **Config Server** | [http://localhost:8888](http://localhost:8888) | Centralized settings. |
| **Config: Chat Service** | [http://localhost:8888/chat-service/default](http://localhost:8888/chat-service/default) | View active config for the chat service. |
| **MySQL Database** | `localhost:3306` | Persistent storage for chat history. |
| **Redis Cache** | `localhost:6379` | High-performance AI response caching. |
| **Kafka Broker** | `localhost:9092` | High-throughput event streaming. |

## 🚀 Microservice APIs (Internal)
| Service | URL | Key Endpoints |
| :--- | :--- | :--- |
| **Chat Service** | [http://localhost:8082](http://localhost:8082) | `/ai/generate`, `/ai/history`, `/actuator/health` |
| **Config Server** | [http://localhost:8888](http://localhost:8888) | `/actuator/health` |
| **Discovery Server** | [http://localhost:8761](http://localhost:8761) | `/actuator/health` |

---

### **Quick Start Command**
```bash
GOOGLE_API_KEY=your_token_here docker-compose up --build
```
