package com.orderservice.dto.response;



import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.orderservice.enums.OrderStatus;

public record OrderResponse(
        Long id,
        Long userId,
        List<OrderItemResponse> items,
        BigDecimal totalAmount,
        OrderStatus status,
        LocalDateTime createdAt
) {
}
