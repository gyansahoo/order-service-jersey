# Order Service - Quick Start Guide

A REST API for managing orders using Spring Boot and Jersey (JAX-RS) with OpenAPI/Swagger documentation support.

## Overview

This application provides:
- **Order Management API**: CRUD operations for orders with validation
- **User API**: Fetch user data from downstream services
- **OpenAPI/Swagger Integration**: Auto-generated API documentation
- **JSON Error Responses**: Proper exception handling with structured error responses
- **WebClient Integration**: Downstream API calls with configurable timeout

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.5**
- **Jersey (JAX-RS)** - REST API framework
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **Swagger/OpenAPI** - API documentation
- **WebFlux WebClient** - HTTP client for downstream APIs

## Project Structure

```
order-service-jersey/
├── pom.xml                                 # Maven build configuration
├── QUICK_START.md                        # This documentation file
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── orderservice/
│   │   │               ├── OrderServiceApplication.java
│   │   │               │
│   │   │               ├── api/
│   │   │               │   └── resource/
│   │   │               │       ├── OrderResource.java          # Order REST endpoints
│   │   │               │       └── UserResource.java           # User REST endpoints
│   │   │               │
│   │   │               ├── config/
│   │   │               │   ├── JerseyConfig.java             # JAX-RS configuration
│   │   │               │   ├── OpenApiConfig.java            # OpenAPI/Swagger config
│   │   │               │   └── WebClientConfig.java          # WebClient configuration
│   │   │               │
│   │   │               ├── domain/
│   │   │               │   ├── Order.java                    # Order entity
│   │   │               │   ├── OrderItem.java                # OrderItem entity
│   │   │               │   └── OrderStatus.java              # Order status enum
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── AddressResponse.java          # Address DTO
│   │   │               │   ├── CompanyResponse.java          # Company DTO
│   │   │               │   ├── GeoResponse.java              # Geo coordinates DTO
│   │   │               │   ├── OrderItemRequest.java         # Order item request
│   │   │               │   ├── OrderItemResponse.java        # Order item response
│   │   │               │   ├── OrderRequest.java             # Order request DTO
│   │   │               │   ├── OrderResponse.java            # Order response DTO
│   │   │               │   ├── OrderStatusUpdateRequest.java # Status update request
│   │   │               │   └── UserResponse.java             # User response DTO
│   │   │               │
│   │   │               ├── exception/
│   │   │               │   ├── ConstraintViolationExceptionMapper.java  # Validation errors
│   │   │               │   ├── ErrorResponse.java                          # Error response DTO
│   │   │               │   ├── GlobalExceptionMapper.java                  # Global exception handler
│   │   │               │   ├── IllegalArgumentExceptionMapper.java         # Illegal argument handler
│   │   │               │   └── OrderNotFoundException.java                 # Custom exception
│   │   │               │
│   │   │               ├── mapper/
│   │   │               │   └── OrderMapper.java              # Entity/DTO conversions
│   │   │               │
│   │   │               ├── openapi/
│   │   │               │   ├── OpenApiJsonResource.java    # OpenAPI JSON endpoint
│   │   │               │   ├── OpenApiYamlResource.java    # OpenAPI YAML endpoint
│   │   │               │   └── SwaggerUIResource.java      # Swagger UI HTML
│   │   │               │
│   │   │               ├── repository/
│   │   │               │   └── OrderRepository.java        # Spring Data JPA repo
│   │   │               │
│   │   │               └── service/
│   │   │                   ├── DownstreamApiClient.java    # WebClient service
│   │   │                   └── OrderService.java           # Order business logic
│   │   │
│   │   └── resources/
│   │       └── application.properties                     # App configuration
│   │
│   └── test/
│       └── java/                                         # Test classes
│
└── target/                                               # Build output
```

### File Count Summary
- **Total Java Files**: 30
- **Configuration Files**: 2 (pom.xml, application.properties)
- **Packages**: 10 (api.resource, config, domain, dto, exception, mapper, openapi, repository, service)

## Configuration Files

### pom.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.5</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>order-service-jersey</artifactId>
    <version>1.0.0</version>
    <name>Order Service - Jersey</name>
    <description>Order Management REST API using Spring Boot and Jersey (JAX-RS)</description>

    <properties>
        <java.version>17</java.version>
    </properties>

    <dependencies>
        <!-- Spring Boot Jersey Starter (JAX-RS) -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-jersey</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>

        <!-- WebClient for downstream API calls -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-webflux</artifactId>
        </dependency>

        <!-- H2 Database -->
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- Jersey JSON Support -->
        <dependency>
            <groupId>org.glassfish.jersey.media</groupId>
            <artifactId>jersey-media-json-jackson</artifactId>
        </dependency>

        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>

        <!-- Test -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>

        <!-- OpenAPI / Swagger for Jersey -->
        <dependency>
            <groupId>io.swagger.core.v3</groupId>
            <artifactId>swagger-jaxrs2-jakarta</artifactId>
            <version>2.2.21</version>
        </dependency>
        <dependency>
            <groupId>org.webjars</groupId>
            <artifactId>swagger-ui</artifactId>
            <version>5.17.14</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### application.properties

```properties
spring.application.name=order-service-jersey
server.port=8080

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:orderdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Jackson Configuration
spring.jackson.serialization.indent_output=true
spring.jackson.date-format=yyyy-MM-dd HH:mm:ss
spring.jackson.time-zone=UTC

# Downstream API Configuration
# downstream.api.base-url=http://localhost:8081
downstream.api.base-url=https://jsonplaceholder.typicode.com
downstream.api.timeout=30000
```

## Source Code

### Main Application

#### OrderServiceApplication.java

```java
package com.example.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
```

### Configuration

#### JerseyConfig.java

```java
package com.example.orderservice.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

import com.example.orderservice.api.resource.OrderResource;
import com.example.orderservice.api.resource.UserResource;
import com.example.orderservice.exception.ConstraintViolationExceptionMapper;
import com.example.orderservice.exception.GlobalExceptionMapper;
import com.example.orderservice.exception.IllegalArgumentExceptionMapper;
import com.example.orderservice.openapi.OpenApiJsonResource;
import com.example.orderservice.openapi.OpenApiYamlResource;
import com.example.orderservice.openapi.SwaggerUIResource;

import jakarta.ws.rs.ApplicationPath;

@Configuration
@ApplicationPath("/api")
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        registerExceptionHandlers();
        registerOpenApiHandlers();
        register(OrderResource.class);
        register(UserResource.class);
    }

    private void registerOpenApiHandlers() {
        register(OpenApiJsonResource.class);
        register(OpenApiYamlResource.class);
        register(SwaggerUIResource.class);
    }

    private void registerExceptionHandlers() {
        register(ConstraintViolationExceptionMapper.class);
        register(IllegalArgumentExceptionMapper.class);
        register(GlobalExceptionMapper.class);
    }
}
```

#### OpenApiConfig.java

```java
package com.example.orderservice.config;

import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Order Service API")
                        .version("1.0.0")
                        .description("REST API for managing orders using Spring Boot and Jersey (JAX-RS)")
                        .contact(new Contact()
                                .name("Order Service Team")
                                .email("team@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }

    @Bean
    public SwaggerConfiguration swaggerConfiguration() {
        SwaggerConfiguration config = new SwaggerConfiguration();
        config.setOpenAPI(customOpenAPI());
        config.setResourcePackages(Set.of("com.example.orderservice.api"));
        return config;
    }
}
```

#### WebClientConfig.java

```java
package com.example.orderservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

@Configuration
public class WebClientConfig {

    @Value("${downstream.api.base-url:http://localhost:8081}")
    private String downstreamBaseUrl;

    @Value("${downstream.api.timeout:30000}")
    private int timeout;

    @Bean
    public WebClient downstreamWebClient() {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofMillis(timeout));

        return WebClient.builder()
                .baseUrl(downstreamBaseUrl)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }
}
```

### API Resources

#### OrderResource.java

```java
package com.example.orderservice.api.resource;

import com.example.orderservice.domain.OrderStatus;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.OrderStatusUpdateRequest;
import com.example.orderservice.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management operations")
public class OrderResource {

    private final OrderService orderService;

    @GET
    @Operation(
        summary = "Get all orders",
        description = "Retrieve a list of all orders",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of orders",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class, type = "array")
                )
            )
        }
    )
    public Response getAllOrders() {
        List<OrderResponse> orders = orderService.getAllOrders();
        return Response.ok(orders).build();
    }

    @GET
    @Path("/{id}")
    @Operation(
        summary = "Get order by ID",
        description = "Retrieve a specific order by its ID",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Order found",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Order not found")
        }
    )
    public Response getOrderById(
            @Parameter(description = "Order ID", required = true) @PathParam("id") Long id) {
        OrderResponse order = orderService.getOrderById(id);
        return Response.ok(order).build();
    }

    @GET
    @Path("/number/{orderNumber}")
    @Operation(
        summary = "Get order by order number",
        description = "Retrieve a specific order by its order number",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Order found",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Order not found")
        }
    )
    public Response getOrderByOrderNumber(
            @Parameter(description = "Order number", required = true) @PathParam("orderNumber") String orderNumber) {
        OrderResponse order = orderService.getOrderByOrderNumber(orderNumber);
        return Response.ok(order).build();
    }

    @GET
    @Path("/customer/{email}")
    @Operation(
        summary = "Get orders by customer email",
        description = "Retrieve all orders for a specific customer",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of orders",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class, type = "array")
                )
            )
        }
    )
    public Response getOrdersByCustomerEmail(
            @Parameter(description = "Customer email", required = true) @PathParam("email") String email) {
        List<OrderResponse> orders = orderService.getOrdersByCustomerEmail(email);
        return Response.ok(orders).build();
    }

    @GET
    @Path("/status/{status}")
    @Operation(
        summary = "Get orders by status",
        description = "Retrieve all orders with a specific status",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of orders",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class, type = "array")
                )
            )
        }
    )
    public Response getOrdersByStatus(
            @Parameter(description = "Order status", required = true) @PathParam("status") OrderStatus status) {
        List<OrderResponse> orders = orderService.getOrdersByStatus(status);
        return Response.ok(orders).build();
    }

    @POST
    @Operation(
        summary = "Create order",
        description = "Create a new order",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Order request",
            required = true,
            content = @Content(schema = @Schema(implementation = OrderRequest.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Order created",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class)
                )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request")
        }
    )
    public Response createOrder(
            @Parameter(description = "Order request", required = true) @Valid OrderRequest request) {
        OrderResponse createdOrder = orderService.createOrder(request);
        return Response.status(Response.Status.CREATED).entity(createdOrder).build();
    }

    @PUT
    @Path("/{id}/status")
    @Operation(
        summary = "Update order status",
        description = "Update the status of an existing order",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Order updated",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = OrderResponse.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Order not found")
        }
    )
    public Response updateOrderStatus(
            @Parameter(description = "Order ID", required = true) @PathParam("id") Long id,
            @Parameter(description = "Status update request", required = true) OrderStatusUpdateRequest request) {
        OrderResponse updatedOrder = orderService.updateOrderStatus(id, request);
        return Response.ok(updatedOrder).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(
        summary = "Delete order",
        description = "Delete an order by its ID",
        responses = {
            @ApiResponse(responseCode = "204", description = "Order deleted"),
            @ApiResponse(responseCode = "404", description = "Order not found")
        }
    )
    public Response deleteOrder(
            @Parameter(description = "Order ID", required = true) @PathParam("id") Long id) {
        orderService.deleteOrder(id);
        return Response.noContent().build();
    }
}
```

#### UserResource.java

```java
package com.example.orderservice.api.resource;

import com.example.orderservice.dto.UserResponse;
import com.example.orderservice.service.DownstreamApiClient;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
@Tag(name = "Users", description = "User management operations")
public class UserResource {
    private final DownstreamApiClient downstreamApiClient;

    @GET
    @Path("/{id}")
    @Operation(
        summary = "Get user by ID",
        description = "Retrieve a specific user by its ID",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "User found",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = UserResponse.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "503", description = "Downstream API unavailable")
        }
    )
    public Response getUserById(@Parameter(description = "User ID", required = true) @PathParam("id") Long id) {
        UserResponse user = downstreamApiClient.fetchData("/users/" + id, UserResponse.class).block();
        return Response.ok(user).build();
    }
}
```

### Domain Models

#### Order.java

```java
package com.example.orderservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String orderNumber;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String customerEmail;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
        item.setOrder(null);
    }
}
```

#### OrderItem.java

```java
package com.example.orderservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String productSku;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal subtotal;

    @PrePersist
    @PreUpdate
    public void calculateSubtotal() {
        this.subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
```

#### OrderStatus.java

```java
package com.example.orderservice.domain;

public enum OrderStatus {
    PENDING,
    CONFIRMED,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
```

### DTOs

#### OrderRequest.java

```java
package com.example.orderservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Customer email is required")
    @Email(message = "Invalid email format")
    private String customerEmail;

    @NotEmpty(message = "Order must contain at least one item")
    @Valid
    private List<OrderItemRequest> items;
}
```

#### OrderResponse.java

```java
package com.example.orderservice.dto;

import com.example.orderservice.domain.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderResponse {
    private Long id;
    private String orderNumber;
    private String customerName;
    private String customerEmail;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemResponse> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

#### OrderItemRequest.java

```java
package com.example.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderItemRequest {

    @NotBlank(message = "Product name is required")
    private String productName;

    @NotBlank(message = "Product SKU is required")
    private String productSku;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @Min(value = 0, message = "Unit price cannot be negative")
    private BigDecimal unitPrice;
}
```

#### OrderItemResponse.java

```java
package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderItemResponse {
    private Long id;
    private String productName;
    private String productSku;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
}
```

#### OrderStatusUpdateRequest.java

```java
package com.example.orderservice.dto;

import com.example.orderservice.domain.OrderStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderStatusUpdateRequest {
    private OrderStatus status;
}
```

#### UserResponse.java

```java
package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String website;
    private AddressResponse address;
    private CompanyResponse company;

}
```

#### AddressResponse.java

```java
package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddressResponse {
    private Long id;
    private String street;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String suite;
    private GeoResponse geo;
}
```

#### GeoResponse.java

```java
package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GeoResponse {
    private String lat;
    private String lng;
}
```

#### CompanyResponse.java

```java
package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyResponse {
    private String name;
    private String catchPhrase;
    private String bs;
}
```

### Exception Handling

#### ErrorResponse.java

```java
package com.example.orderservice.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
```

#### OrderNotFoundException.java

```java
package com.example.orderservice.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}
```

#### GlobalExceptionMapper.java

```java
package com.example.orderservice.exception;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

import org.springframework.web.reactive.function.client.WebClientRequestException;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) { 
        if (exception instanceof OrderNotFoundException || exception instanceof NotFoundException) {
            ErrorResponse error = ErrorResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .status(Response.Status.NOT_FOUND.getStatusCode())
                    .error("Not Found")
                    .message(exception.getMessage())
                    .build();
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(error)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        if (exception instanceof WebClientRequestException) {
            ErrorResponse error = ErrorResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .status(Response.Status.SERVICE_UNAVAILABLE.getStatusCode())
                    .error(exception.getCause().getClass().getSimpleName())
                    .message(exception.getCause().getMessage())
                    .build();
            return Response.status(Response.Status.SERVICE_UNAVAILABLE)
                    .entity(error)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode())
                .error("Internal Server Error")
                .message("An unexpected error occurred")
                .build();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
```

#### ConstraintViolationExceptionMapper.java

```java
package com.example.orderservice.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Provider
@jakarta.annotation.Priority(Priorities.USER)
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        String violations = exception.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));
        
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(Response.Status.BAD_REQUEST.getStatusCode())
                .error("Validation Failed")
                .message(violations)
                .build();
        
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
```

#### IllegalArgumentExceptionMapper.java

```java
package com.example.orderservice.exception;

import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

@Provider
@jakarta.annotation.Priority(Priorities.USER)
public class IllegalArgumentExceptionMapper implements ExceptionMapper<IllegalArgumentException> {

    @Override
    public Response toResponse(IllegalArgumentException exception) {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(Response.Status.BAD_REQUEST.getStatusCode())
                .error("Bad Request")
                .message(exception.getMessage())
                .build();
        
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
```

### OpenAPI Resources

#### OpenApiJsonResource.java

```java
package com.example.orderservice.openapi;

import io.swagger.v3.core.util.Json;
import io.swagger.v3.jaxrs2.Reader;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Path("/openapi.json")
@Hidden
public class OpenApiJsonResource {

    private final OpenAPI openAPI;

    @Inject
    public OpenApiJsonResource(SwaggerConfiguration swaggerConfiguration, ResourceConfig resourceConfig) {
        this.openAPI = buildOpenAPI(swaggerConfiguration, resourceConfig);
    }

    private OpenAPI buildOpenAPI(SwaggerConfiguration config, ResourceConfig resourceConfig) {
        try {
            // Get all registered classes from Jersey ResourceConfig, filter out Jersey internals and WADL
            Set<Class<?>> classes = resourceConfig.getClasses().stream()
                .filter(c -> !c.getName().startsWith("org.glassfish.jersey"))
                .filter(c -> !c.getName().toLowerCase().contains("wadl"))
                .filter(c -> !c.getName().contains("WadlResource"))
                .collect(Collectors.toSet());
            
            // Use swagger Reader to parse JAX-RS annotations
            Reader reader = new Reader(config.getOpenAPI());
            OpenAPI oas = reader.read(classes);
            
            // Also remove any WADL paths that might have been added
            if (oas.getPaths() != null) {
                oas.getPaths().entrySet().removeIf(entry -> 
                    entry.getKey().contains("application.wadl") || 
                    entry.getKey().toLowerCase().contains("wadl") ||
                    entry.getKey().equals("/application.wadl") ||
                    entry.getKey().startsWith("/application.wadl/")
                );
            }
            
            // Add /api base path to servers
            oas.setServers(List.of(new Server().url("/api")));
            
            return oas;
        } catch (Exception e) {
            // Fallback to basic OpenAPI
            return config.getOpenAPI();
        }
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOpenApiJson() {
        try {
            String json = Json.pretty(openAPI);
            return Response.ok(json).type(MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            return Response.serverError().entity("Error generating JSON: " + e.getMessage()).build();
        }
    }
}
```

#### OpenApiYamlResource.java

```java
package com.example.orderservice.openapi;

import io.swagger.v3.core.util.Yaml;
import io.swagger.v3.jaxrs2.Reader;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Path("/openapi.yaml")
@Hidden
public class OpenApiYamlResource {

    private final OpenAPI openAPI;

    @Inject
    public OpenApiYamlResource(SwaggerConfiguration swaggerConfiguration, ResourceConfig resourceConfig) {
        this.openAPI = buildOpenAPI(swaggerConfiguration, resourceConfig);
    }

    private OpenAPI buildOpenAPI(SwaggerConfiguration config, ResourceConfig resourceConfig) {
        try {
            // Get all registered classes from Jersey ResourceConfig, filter out Jersey internals and WADL
            Set<Class<?>> classes = resourceConfig.getClasses().stream()
                .filter(c -> !c.getName().startsWith("org.glassfish.jersey"))
                .filter(c -> !c.getName().toLowerCase().contains("wadl"))
                .filter(c -> !c.getName().contains("WadlResource"))
                .collect(Collectors.toSet());
            
            // Use swagger Reader to parse JAX-RS annotations
            Reader reader = new Reader(config.getOpenAPI());
            OpenAPI oas = reader.read(classes);
            
            // Also remove any WADL paths that might have been added
            if (oas.getPaths() != null) {
                oas.getPaths().entrySet().removeIf(entry -> 
                    entry.getKey().contains("application.wadl") || 
                    entry.getKey().toLowerCase().contains("wadl") ||
                    entry.getKey().equals("/application.wadl") ||
                    entry.getKey().startsWith("/application.wadl/")
                );
            }
            
            // Add /api base path to servers
            oas.setServers(List.of(new Server().url("/api")));
            
            return oas;
        } catch (Exception e) {
            // Fallback to basic OpenAPI
            return config.getOpenAPI();
        }
    }

    @GET
    @Produces("text/plain")
    public Response getOpenApiYaml() {
        try {
            String yaml = Yaml.pretty(openAPI);
            return Response.ok(yaml).type("text/plain; charset=UTF-8").build();
        } catch (Exception e) {
            return Response.serverError().entity("Error generating YAML: " + e.getMessage()).build();
        }
    }
}
```

#### SwaggerUIResource.java

```java
package com.example.orderservice.openapi;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;

@Component
@Path("/swagger-ui")
@Hidden
public class SwaggerUIResource {

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response getSwaggerUI() {
        String html = """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <title>Swagger UI</title>
                <link rel="stylesheet" type="text/css" href="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui.css" />
                <style>
                    html { box-sizing: border-box; overflow: -moz-scrollbars-vertical; overflow-y: scroll; }
                    *, *:before, *:after { box-sizing: inherit; }
                    body { margin:0; background: #fafafa; }
                </style>
            </head>
            <body>
                <div id="swagger-ui"></div>
                <script src="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui-bundle.js" crossorigin></script>
                <script src="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui-standalone-preset.js" crossorigin></script>
                <script>
                    window.onload = function() {
                        window.ui = SwaggerUIBundle({
                            url: '/api/openapi.json',
                            dom_id: '#swagger-ui',
                            deepLinking: true,
                            presets: [
                                SwaggerUIBundle.presets.apis,
                                SwaggerUIStandalonePreset
                            ],
                            plugins: [
                                SwaggerUIBundle.plugins.DownloadUrl
                            ],
                            layout: "StandaloneLayout"
                        });
                    };
                </script>
            </body>
            </html>
            """;
        return Response.ok(html).build();
    }
}
```

### Services

#### OrderService.java

```java
package com.example.orderservice.service;

import com.example.orderservice.domain.Order;
import com.example.orderservice.domain.OrderStatus;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.OrderStatusUpdateRequest;
import com.example.orderservice.exception.OrderNotFoundException;
import com.example.orderservice.mapper.OrderMapper;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(OrderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
        return OrderMapper.toResponse(order);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderByOrderNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with order number: " + orderNumber));
        return OrderMapper.toResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByCustomerEmail(String email) {
        return orderRepository.findByCustomerEmail(email).stream()
                .map(OrderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream()
                .map(OrderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse createOrder(OrderRequest request) {
        Order order = OrderMapper.toEntity(request);
        Order savedOrder = orderRepository.save(order);
        return OrderMapper.toResponse(savedOrder);
    }

    public OrderResponse updateOrderStatus(Long id, OrderStatusUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
        order.setStatus(request.getStatus());
        Order updatedOrder = orderRepository.save(order);
        return OrderMapper.toResponse(updatedOrder);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
```

#### DownstreamApiClient.java

```java
package com.example.orderservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class DownstreamApiClient {
    private static final String DOWNSTREAM_API_ERROR = "Downstream API error: ";
    private static final String ERROR_CALLING_DOWNSTREAM_API = "Error calling downstream API: ";
    @Value("${downstream.api.base-url}")
    private String downstreamApiBaseUrl;
    @Value("${downstream.api.timeout}")
    private int downstreamApiTimeout;
    private final WebClient downstreamWebClient;

    public <T> Mono<T> fetchData(String path, Class<T> responseType) {
        log.info("Fetching data from downstream API: {}{}", downstreamApiBaseUrl, path);
        return downstreamWebClient.get()
                .uri(downstreamApiBaseUrl + path)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> clientResponse.bodyToMono(responseType)
                                .map(error -> new RuntimeException(DOWNSTREAM_API_ERROR + error))
                )
                .bodyToMono(responseType)
                .timeout(Duration.ofSeconds(downstreamApiTimeout))
                .doOnError(error -> log.error(ERROR_CALLING_DOWNSTREAM_API, error.getMessage()));
    }

    public <T> Mono<T> postData(String path, Object requestBody, Class<T> responseType) {
        log.info("Posting data to downstream API: {}{}", downstreamApiBaseUrl, path);
        return downstreamWebClient.post()
                .uri(downstreamApiBaseUrl + path)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> clientResponse.bodyToMono(responseType)
                                .map(error -> new RuntimeException(DOWNSTREAM_API_ERROR + error))
                )
                .bodyToMono(responseType)
                .timeout(Duration.ofSeconds(downstreamApiTimeout))
                .doOnError(error -> log.error(ERROR_CALLING_DOWNSTREAM_API, error.getMessage()));
    }
}
```

### Repository

#### OrderRepository.java

```java
package com.example.orderservice.repository;

import com.example.orderservice.domain.Order;
import com.example.orderservice.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    List<Order> findByCustomerEmail(String customerEmail);

    List<Order> findByStatus(OrderStatus status);

    boolean existsByOrderNumber(String orderNumber);
}
```

### Mapper

#### OrderMapper.java

```java
package com.example.orderservice.mapper;

import com.example.orderservice.domain.Order;
import com.example.orderservice.domain.OrderItem;
import com.example.orderservice.dto.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class OrderMapper {

    public static Order toEntity(OrderRequest request) {
        Order order = Order.builder()
                .orderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .totalAmount(BigDecimal.ZERO)
                .build();

        List<OrderItem> items = request.getItems().stream()
                .map(itemRequest -> OrderItem.builder()
                        .productName(itemRequest.getProductName())
                        .productSku(itemRequest.getProductSku())
                        .quantity(itemRequest.getQuantity())
                        .unitPrice(itemRequest.getUnitPrice())
                        .subtotal(itemRequest.getUnitPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())))
                        .order(order)
                        .build())
                .collect(Collectors.toList());

        order.setItems(items);
        order.setTotalAmount(calculateTotal(items));

        return order;
    }

    public static OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerName(order.getCustomerName())
                .customerEmail(order.getCustomerEmail())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .items(order.getItems().stream()
                        .map(OrderMapper::toItemResponse)
                        .collect(Collectors.toList()))
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

    public static OrderItemResponse toItemResponse(OrderItem item) {
        return OrderItemResponse.builder()
                .id(item.getId())
                .productName(item.getProductName())
                .productSku(item.getProductSku())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(item.getSubtotal())
                .build();
    }

    private static BigDecimal calculateTotal(List<OrderItem> items) {
        return items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
```

## API Endpoints

### Orders API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| GET | `/api/orders/number/{orderNumber}` | Get order by order number |
| GET | `/api/orders/customer/{email}` | Get orders by customer email |
| GET | `/api/orders/status/{status}` | Get orders by status |
| POST | `/api/orders` | Create a new order |
| PUT | `/api/orders/{id}/status` | Update order status |
| DELETE | `/api/orders/{id}` | Delete an order |

### Users API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/{id}` | Get user by ID from downstream API |

### Documentation

| Endpoint | Description |
|----------|-------------|
| `/api/swagger-ui` | Swagger UI HTML page |
| `/api/openapi.json` | OpenAPI specification (JSON) |
| `/api/openapi.yaml` | OpenAPI specification (YAML) |

### Database Console

| Endpoint | Description |
|----------|-------------|
| `/h2-console` | H2 Database console |

## Running the Application

### Prerequisites

- Java 17 or higher
- Maven 3.8+

### Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Access Points

- **Application**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/api/swagger-ui
- **OpenAPI JSON**: http://localhost:8080/api/openapi.json
- **OpenAPI YAML**: http://localhost:8080/api/openapi.yaml
- **H2 Console**: http://localhost:8080/h2-console

## Sample API Requests

### Create Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "items": [
      {
        "productName": "Widget",
        "productSku": "WIDGET-001",
        "quantity": 2,
        "unitPrice": 19.99
      }
    ]
  }'
```

### Get User from Downstream API

```bash
curl http://localhost:8080/api/users/1
```

## Error Response Format

All errors return JSON responses:

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Order not found with id: 123"
}
```
