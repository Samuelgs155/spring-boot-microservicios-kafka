# Pizza Ordering Platform 🍕

Sistema distribuido basado en microservicios desarrollado con Spring Boot, Apache Kafka y PostgreSQL.

## Arquitectura

```text
                   +----------------+
                   |    Postman     |
                   +--------+-------+
                            |
                            v
                   +----------------+
                   | API Gateway    |
                   | Port 8080      |
                   +--------+-------+
                            |
                            v
                 +--------------------+
                 | Orders Service     |
                 | Port 8081          |
                 +---------+----------+
                           |
                           | Publish Event
                           v
                    +-------------+
                    |   Kafka     |
                    +------+------+ 
                           |
            +--------------+--------------+
            |                             |
            v                             v
+---------------------+      +----------------------+
| Kitchen Service     |      | Notification Service |
+---------------------+      +----------------------+

                           |
                           v
                    +-------------+
                    | PostgreSQL  |
                    +-------------+
```

Tecnologías

- Java 21
- Spring Boot 3
- Spring Cloud Gateway
- Spring Data JPA
- PostgreSQL
- Apache Kafka
- Docker
- Docker Compose
- Lombok
- Gradle

Microservicios
Gateway

Responsabilidades:

Enrutamiento
API Key Validation
Rate Limiting
Seguridad

Puerto:
 - 8080

Orders Service

Responsabilidades:

Crear pedidos
Persistir pedidos
Publicar eventos Kafka

Puerto:
 - 8081


Kitchen Service

Responsabilidades:

Consumir eventos de pedidos
Procesar preparación

Notification Service

Responsabilidades:

Consumir eventos
Simular envío de notificaciones


Seguridad

El acceso a la API se realiza mediante API Key.

Header requerido:
 - X-API-KEY: portfolio-secret-key


Ejemplo:
curl -X POST http://localhost:8080/orders \
-H "X-API-KEY: portfolio-secret-key" \
-H "Content-Type: application/json"

Event Driven Architecture

Cuando se crea un pedido:

Order Created
      |
      v
Kafka Topic
      |
      +----> Kitchen Service
      |
      +----> Notification Service


Docker Compose

Levantar toda la plataforma:
docker-compose up -d

Servicios:
PostgreSQL
Kafka
Zookeeper

Crear pedido

Endpoint:

POST /orders
{
  "customerName": "Sam",
  "address": "Calle Mayor 10, Madrid",
  "items": [
    {
      "pizzaName": "Margarita",
      "size": "MEDIUM",
      "quantity": 2
    }
  ]
}

Autor

Desarrollado como proyecto de portfolio para demostrar:

Arquitectura de Microservicios
Event-Driven Architecture
API Gateway Pattern
Seguridad
Mensajería Asíncrona
Integración con Kafka
