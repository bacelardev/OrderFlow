package com.bacelar.orderflow.validation;

import com.bacelar.orderflow.domain.PaymentMethod;
import com.bacelar.orderflow.dto.CreateOrderRequest;
import com.bacelar.orderflow.dto.OrderItemRequest;
import com.bacelar.orderflow.exception.BusinessException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderValidationChainTest {

    private OrderValidationHandler chain() {
        var customer = new CustomerValidationHandler();
        var items = new ItemsValidationHandler();
        var stock = new StockValidationHandler();
        customer.linkWith(items).linkWith(stock);
        return customer;
    }

    @Test
    void shouldApproveValidRequest() {
        var request = new CreateOrderRequest(
                "Guilherme",
                PaymentMethod.PIX,
                List.of(new OrderItemRequest("Teclado", 2, new BigDecimal("199.90")))
        );

        assertDoesNotThrow(() -> chain().validate(request));
    }

    @Test
    void shouldRejectQuantityAboveSimulatedStock() {
        var request = new CreateOrderRequest(
                "Guilherme",
                PaymentMethod.PIX,
                List.of(new OrderItemRequest("Teclado", 51, new BigDecimal("199.90")))
        );

        assertThrows(BusinessException.class, () -> chain().validate(request));
    }
}
