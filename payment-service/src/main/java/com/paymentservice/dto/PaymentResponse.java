package com.paymentservice.dto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.paymentservice.enums.PaymentMethod;
import com.paymentservice.enums.PaymentStatus;

public record PaymentResponse(
        Long id,
        Long orderId,
        Long userId,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        PaymentStatus status,
        LocalDateTime createdAt
) {
}
