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
