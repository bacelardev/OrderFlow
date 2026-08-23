package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.domain.PaymentMethod;

public interface PaymentStrategy {

    PaymentMethod supportedMethod();

    PaymentResult process(Order order);
}
