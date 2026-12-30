package com.paymentservice.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

import com.paymentservice.enums.PaymentMethod;

public record PaymentRequest(
        @NotNull
        Long orderId,

        @NotNull
        Long userId,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal amount,

        @NotNull
        PaymentMethod paymentMethod

) {
}