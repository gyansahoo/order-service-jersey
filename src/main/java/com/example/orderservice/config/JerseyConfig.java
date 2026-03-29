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
