# Basta con ejecutar el script siguiente
./ejecucion.sh

# BDD
La base de datos se crea automaticamente 


# Ejecucion Manual
En caso de ejecutar el proyecto de forma manual se deben ejecutar los proyectos en el sigueinte orden

mvn clean install payment-order-domain

mvn clean install payment-order-application

mvn clean install payment-order-infrastructure

Crear una base de datos postgres 15

se ejecuta en el siguiente link http://localhost:8080

# Prompts que se ejecutaron

1.Las principales correciones que se realizan son aplicacion de buenas practicas o CLEAN CODE,
en caso de ser necesario se puede aplicar principios SOLID.
2.Para la parte de la capa de infraestructura al utilizar ya un framework podemos aplicar anotaciones que
nos facilitan la escritura de codigo.
3.Tambien se corrigen el nombrado de las entidades, depende mucho como se defina la estructura de las
tablas y campos.
4.se documenta cada fimrma de contrato con javadoc ya que esto no genera la IA


Actúa como un arquitecto de software experto en BIAN (Banking Industry Architecture Network).

Analiza el siguiente WSDL de un servicio SOAP legado de órdenes de pago:
[pegar el WSDL completo]

Tareas:
1. Identifica las operaciones SOAP y sus campos
2. Mapea este servicio al Service Domain "Payment Initiation" de BIAN
3. Específicamente al Behavior Qualifier "PaymentOrder"
4. Define el mapping de campos SOAP a campos BIAN
5. Identifica los estados del ciclo de vida según BIAN
6. Propón la estructura REST (recursos, verbos HTTP, URIs)

Formato de respuesta: tabla de mapping + justificación de decisiones

Genera un contrato OpenAPI 3.0 para un servicio REST de Payment Initiation alineado con BIAN.

Requisitos:
- Service Domain: Payment Initiation
- Behavior Qualifier: PaymentOrder
- Endpoints requeridos:
  * POST /payment-initiation/payment-orders (Initiate)
  * GET /payment-initiation/payment-orders/{id} (Retrieve)
  * GET /payment-initiation/payment-orders/{id}/status (Retrieve Status)

Campos del dominio (del WSDL legacy):
- externalId, debtorIban, creditorIban, amount, currency
- remittanceInfo, requestedExecutionDate
- Estados: ACCEPTED, PENDING, SETTLED, REJECTED

Incluye:
- Schemas completos con validations
- Responses 200, 201, 400, 404, 500
- RFC 7807 para errores (application/problem+json)
- Descripciones claras según nomenclatura BIAN

Prompt 3: Arquitectura Hexagonal - Estructura
Genera la estructura de paquetes para un microservicio Spring Boot 3 con arquitectura hexagonal (puertos y adaptadores) para un servicio de Payment Orders.

Requisitos:
- Java 21
- Spring Boot 3.x
- Arquitectura hexagonal con:
  * domain: entidades, value objects, excepciones de dominio
  * application: casos de uso (ports), DTOs internos
  * infrastructure/adapters/input/rest: controllers
  * infrastructure/adapters/output: repositories, clients externos
  * config: configuración de beans

Dame:
1. Estructura completa de carpetas
2. Nombres de clases principales en cada capa
3. Explicación de responsabilidades de cada capa

Prompt 4: Generación de Entidades de Dominio
Genera las entidades de dominio para un servicio de Payment Orders siguiendo DDD y arquitectura hexagonal.

Campos necesarios:
- paymentOrderId (UUID)
- externalId
- debtorIban, creditorIban
- amount (BigDecimal), currency
- remittanceInfo
- requestedExecutionDate
- status (enum: ACCEPTED, PENDING, SETTLED, REJECTED)
- createdAt, updatedAt

Requisitos:
- Validaciones en el dominio (invariantes)
- Value Objects para: Money, Iban, PaymentOrderStatus
- Builder pattern
- Métodos de negocio (ej: canBeModified(), isSettled())
- Sin anotaciones de frameworks (dominio puro)

Prompt 5: Casos de Uso (Application Layer)
Genera los casos de uso (puertos de entrada) para el servicio Payment Orders en arquitectura hexagonal.

Casos de uso necesarios:
1. InitiatePaymentOrderUseCase
2. RetrievePaymentOrderUseCase
3. RetrievePaymentOrderStatusUseCase

Cada caso de uso debe:
- Ser una interfaz con un método execute()
- Recibir un Command/Query object
- Retornar un Result object
- Incluir manejo de excepciones de dominio
- Tener su implementación con lógica de negocio básica

Tecnologías: Java 21, records para Commands/Queries

Prompt 6: Generación de Tests Unitarios
Genera tests unitarios completos usando JUnit 5, Mockito y AssertJ para:

1. Entidad de dominio PaymentOrder
   - Validaciones
   - Transiciones de estado
   - Value objects

2. Caso de uso InitiatePaymentOrderUseCase
   - Escenario exitoso
   - Validaciones fallidas
   - Manejo de excepciones

Requisitos:
- Given-When-Then structure
- Assertions con AssertJ
- Mocks con Mockito
- Cobertura de happy path y edge cases
- Nombres descriptivos de tests
Prompt 7: Tests de Integración
Genera tests de integración E2E para los endpoints REST del servicio Payment Orders.

Endpoints a probar:
- POST /payment-initiation/payment-orders
- GET /payment-initiation/payment-orders/{id}
- GET /payment-initiation/payment-orders/{id}/status

Requisitos:
- RestAssured o WebTestClient
- @SpringBootTest
- Test data builders
- Validación de status codes, headers, body
- Casos: creación exitosa, validaciones, not found, errores
Prompt 8: Configuración Docker
Genera la configuración Docker completa para el microservicio Payment Orders:

1. Dockerfile multi-stage:
   - Stage 1: build con Maven
   - Stage 2: runtime con JRE 21 slim

2. docker-compose.yml con:
   - Servicio Spring Boot
   - PostgreSQL (si usas persistencia)
   - Variables de entorno
   - Health checks
   - Networking

Requisitos:
- Optimizado para tamaño
- Non-root user
- Exposición de puerto 8080
