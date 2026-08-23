package com.bacelar.orderflow.mapper;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.dto.OrderItemResponse;
import com.bacelar.orderflow.dto.OrderResponse;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {
        var items = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getId(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.subtotal()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getPaymentMethod(),
                order.getStatus(),
                order.getTotal(),
                order.getPaymentMessage(),
                order.getCreatedAt(),
                items
        );
    }
}
