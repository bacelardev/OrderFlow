package com.bacelar.orderflow.dto;

import com.bacelar.orderflow.domain.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest(
        @NotBlank(message = "O nome do cliente é obrigatório")
        @Size(max = 120, message = "O nome do cliente deve ter no máximo 120 caracteres")
        String customerName,

        @NotNull(message = "A forma de pagamento é obrigatória")
        PaymentMethod paymentMethod,

        @NotEmpty(message = "O pedido deve possuir pelo menos um item")
        List<@Valid OrderItemRequest> items
) {
}
