# Invoice Consumer Service

This is a Spring Boot application designed to consumer invoice events from Apache Kafka topic.

## Prerequisites

*   **Java 17** or higher
*   **Maven**
*   **Docker Desktop** (or any local Docker client)

## Getting Started

### 1. Setup Infrastructure
The project includes a `docker-compose.yml` file located in `src/main/resources`. You must start this container first to provide the Kafka broker.

```bash
# Navigate to the resources folder
cd src/main/resources

# Start Kafka
docker-compose up -d
```

### 2. Run the Application
Once the Kafka container is up and running, you can start the application by executing the main class:

*   **Main Class:** `InvoiceConsumerServiceApplication.java`
*   **Command Line:** `mvn spring-boot:run`

## How it Works

1.  **Kafka Setup:** The `docker-compose.yml` spins up a single-node Apache Kafka (v3.7.0) instance in KRaft mode.
2.  **Consumer:** Upon startup,  invoice event receive from kafka topic if already event is publisherd.

## Kafka Configuration Details

The local broker is configured with the following properties:
*   **Image:** `apache/kafka:3.7.0`
*   **Port:** `9092`
*   **Partitions:** `3`
*   **Storage:** Persistent volume mapped to `kafka-data`.

```yaml
# Summary of docker-compose.yml
version: '3.8'
services:
  kafka:
    image: apache/kafka:3.7.0
    ports:
      - "9092:9092"
    environment:
      KAFKA_PROCESS_ROLES: broker,controller
      KAFKA_LISTENERS: PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093
      ...
```
