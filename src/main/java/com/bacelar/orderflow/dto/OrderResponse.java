package com.bacelar.orderflow.dto;

import com.bacelar.orderflow.domain.OrderStatus;
import com.bacelar.orderflow.domain.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        String customerName,
        PaymentMethod paymentMethod,
        OrderStatus status,
        BigDecimal total,
        String paymentMessage,
        LocalDateTime createdAt,
        List<OrderItemResponse> items
) {
}
