package com.bacelar.orderflow.validation;

import com.bacelar.orderflow.dto.CreateOrderRequest;
import com.bacelar.orderflow.exception.BusinessException;

public class ItemsValidationHandler extends OrderValidationHandler {

    @Override
    protected void doValidate(CreateOrderRequest request) {
        if (request.items() == null || request.items().isEmpty()) {
            throw new BusinessException("O pedido deve possuir pelo menos um item.");
        }
    }
}
