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
