package com.bacelar.orderflow.validation;

import com.bacelar.orderflow.dto.CreateOrderRequest;

public abstract class OrderValidationHandler {

    private OrderValidationHandler next;

    public OrderValidationHandler linkWith(OrderValidationHandler next) {
        this.next = next;
        return next;
    }

    public final void validate(CreateOrderRequest request) {
        doValidate(request);

        if (next != null) {
            next.validate(request);
        }
    }

    protected abstract void doValidate(CreateOrderRequest request);
}
