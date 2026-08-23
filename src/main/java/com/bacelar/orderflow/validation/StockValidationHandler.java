package com.bacelar.orderflow.validation;

import com.bacelar.orderflow.dto.CreateOrderRequest;
import com.bacelar.orderflow.dto.OrderItemRequest;
import com.bacelar.orderflow.exception.BusinessException;

public class StockValidationHandler extends OrderValidationHandler {

    private static final int MAX_QUANTITY_PER_ITEM = 50;

    @Override
    protected void doValidate(CreateOrderRequest request) {
        for (OrderItemRequest item : request.items()) {
            if (item.quantity() != null && item.quantity() > MAX_QUANTITY_PER_ITEM) {
                throw new BusinessException(
                        "Estoque insuficiente para o produto '%s'. Limite simulado: %d unidades."
                                .formatted(item.productName(), MAX_QUANTITY_PER_ITEM)
                );
            }
        }
    }
}
