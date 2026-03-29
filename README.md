# Order Management Service - Jersey (JAX-RS)

A RESTful Order Management API built with Spring Boot and Jersey (JAX-RS).

## Features

- CRUD operations for orders
- Order status management
- Order item management
- H2 in-memory database
- Bean validation
- Global exception handling

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.5**
- **Jersey (JAX-RS)** - REST framework
- **Spring Data JPA** - Data access
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **Maven** - Build tool

## Project Structure

```
order-service-jersey/
├── src/main/java/com/example/orderservice/
│   ├── OrderServiceApplication.java
│   ├── api/
│   │   ├── OrderResource.java          # JAX-RS REST endpoints
│   │   └── GlobalExceptionMapper.java  # Exception handling
│   ├── config/
│   │   └── JerseyConfig.java           # Jersey configuration
│   ├── domain/
│   │   ├── Order.java                  # Order entity
│   │   ├── OrderItem.java              # Order item entity
│   │   └── OrderStatus.java            # Order status enum
│   ├── dto/
│   │   ├── OrderRequest.java           # Create order request
│   │   ├── OrderResponse.java          # Order response
│   │   ├── OrderItemRequest.java       # Order item request
│   │   ├── OrderItemResponse.java      # Order item response
│   │   └── OrderStatusUpdateRequest.java
│   ├── exception/
│   │   ├── OrderNotFoundException.java
│   │   └── ErrorResponse.java
│   ├── mapper/
│   │   └── OrderMapper.java            # DTO/Entity mapper
│   ├── repository/
│   │   └── OrderRepository.java        # JPA repository
│   └── service/
│       └── OrderService.java           # Business logic
└── src/main/resources/
    └── application.properties
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| GET | `/api/orders/number/{orderNumber}` | Get order by order number |
| GET | `/api/orders/customer/{email}` | Get orders by customer email |
| GET | `/api/orders/status/{status}` | Get orders by status |
| POST | `/api/orders` | Create new order |
| PUT | `/api/orders/{id}/status` | Update order status |
| DELETE | `/api/orders/{id}` | Delete order |

## Order Status Values

- `PENDING` - Order is pending
- `CONFIRMED` - Order confirmed
- `PROCESSING` - Order being processed
- `SHIPPED` - Order shipped
- `DELIVERED` - Order delivered
- `CANCELLED` - Order cancelled

## Running the Application

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Build & Run

```bash
# Navigate to project directory
cd order-service-jersey

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### H2 Console

Access the H2 database console at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:orderdb`
- Username: `sa`
- Password: (leave empty)

## Example Usage

### Create an Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "customerEmail": "john.doe@example.com",
    "items": [
      {
        "productName": "Laptop",
        "productSku": "LAPTOP-001",
        "quantity": 1,
        "unitPrice": 999.99
      },
      {
        "productName": "Mouse",
        "productSku": "MOUSE-001",
        "quantity": 2,
        "unitPrice": 29.99
      }
    ]
  }'
```

### Get All Orders

```bash
curl http://localhost:8080/api/orders
```

### Get Order by ID

```bash
curl http://localhost:8080/api/orders/1
```

### Update Order Status

```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "CONFIRMED"}'
```

### Delete Order

```bash
curl -X DELETE http://localhost:8080/api/orders/1
```

## OpenAPI Documentation

Now let me check the Jersey configuration to properly integrate OpenAPI:


For Jersey JAX-RS, I need to use the correct springdoc dependency. Let me fix this and add the proper configuration:

Let me fix the dependencies properly for Jersey:

Now let me update the Jersey configuration to register the OpenAPI resources:


Now let me create an OpenAPI configuration class:

Now let me add OpenAPI annotations to the OrderResource class:

Let me verify the build compiles correctly:

OpenAPI spec has been added to the project. Here's what was configured:

**Changes made:**

1. **[pom.xml](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/pom.xml:0:0-0:0)** - Added dependencies:
   - `springdoc-openapi-starter-webmvc-ui` for Swagger UI
   - `swagger-jaxrs2-jakarta` for JAX-RS OpenAPI support

2. **[JerseyConfig.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/JerseyConfig.java:0:0-0:0)** - Registered `OpenApiResource` to expose `/api/openapi.json` endpoint

3. **[OpenApiConfig.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/OpenApiConfig.java:0:0-0:0)** (new) - Spring bean defining API metadata (title, version, description)

4. **[OrderResource.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/api/OrderResource.java:0:0-0:0)** - Added `@Tag` and `@Operation` annotations for documentation

**Access points after running the app:**
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api/openapi.json`

Yes. We can generate OpenAPI spec directly from JAX-RS annotations using swagger-core without the Spring MVC controller. Let me reconfigure this:

Let me take a simpler approach using just the built-in swagger-jaxrs2 functionality:

Now update [application.properties](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/resources/application.properties:0:0-0:0) to remove springdoc config and add swagger config:

Now update [OpenApiConfig](cci:2://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/OpenApiConfig.java:12:0-37:1) to properly configure swagger for JAX-RS:

Let me verify the SwaggerUIResource is correct:

Done. The configuration now uses **pure JAX-RS/Jersey** without Spring MVC controllers:

**Changes made:**

1. **[pom.xml](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/pom.xml:0:0-0:0)** - Removed springdoc and spring-boot-starter-web, kept only `swagger-jaxrs2-jakarta` and `swagger-ui` webjar

2. **[JerseyConfig.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/JerseyConfig.java:0:0-0:0)** - Registers:
   - `OpenApiResource` (from swagger-jaxrs2) → provides `/api/openapi.json`
   - [SwaggerUIResource](cci:2://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/api/SwaggerUIResource.java:9:0-55:1) → provides `/api/swagger-ui`

3. **[OpenApiConfig.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/OpenApiConfig.java:0:0-0:0)** - Configures `SwaggerConfiguration` to scan `com.example.orderservice.api` package

4. **[application.properties](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/resources/application.properties:0:0-0:0)** - Removed springdoc config, added swagger package config

5. **[SwaggerUIResource.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/api/SwaggerUIResource.java:0:0-0:0)** - Serves Swagger UI HTML loading spec from `/api/openapi.json`

**Access points:**
- OpenAPI JSON: `http://localhost:8080/api/openapi.json`
- Swagger UI: `http://localhost:8080/api/swagger-ui`

The `swagger-jaxrs2-jakarta` library automatically scans all JAX-RS resources (`@Path` annotated classes) in the configured package and generates the OpenAPI spec from the annotations.

## OpenAPI Endpoint Details

`openapi.json` is served by `OpenApiResource` (registered in [JerseyConfig.java](cci:7://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/JerseyConfig.java:0:0-0:0)) at:

```
/api/openapi.json
```

This is because:
- `@ApplicationPath("/api")` sets the base path to [/api](cci:9://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/api:0:0-0:0)
- `OpenApiResource` from swagger-jaxrs2 serves the spec at `/openapi.json` relative to the base

The Swagger UI at `/api/swagger-ui` loads from this URL.

## YAML Endpoint

Done. Created [OpenApiYamlResource](cci:2://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/api/OpenApiYamlResource.java:13:0-31:1) that extends `OpenApiResource` and serves YAML at:

```
/api/openapi.yaml
```

The resource converts the JSON response to YAML using `Yaml.pretty()` from swagger-core. It's registered in [JerseyConfig](cci:2://file:///Users/gsahoo/CascadeProjects/order-service-jersey/src/main/java/com/example/orderservice/config/JerseyConfig.java:15:0-32:1) alongside the existing JSON endpoint.

**Available endpoints:**
- `/api/openapi.json` - JSON spec
- `/api/openapi.yaml` - YAML spec (new)
- `/api/swagger-ui` - Swagger UI