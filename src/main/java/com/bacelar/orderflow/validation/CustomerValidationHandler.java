package com.bacelar.orderflow.validation;

import com.bacelar.orderflow.dto.CreateOrderRequest;
import com.bacelar.orderflow.exception.BusinessException;

public class CustomerValidationHandler extends OrderValidationHandler {

    @Override
    protected void doValidate(CreateOrderRequest request) {
        if (request.customerName() == null || request.customerName().isBlank()) {
            throw new BusinessException("O pedido precisa estar associado a um cliente válido.");
        }
    }
}
