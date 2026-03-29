package com.example.orderservice.dto;

import com.example.orderservice.domain.OrderStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderStatusUpdateRequest {
    private OrderStatus status;
}
