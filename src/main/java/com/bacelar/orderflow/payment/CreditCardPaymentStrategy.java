package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.domain.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod supportedMethod() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public PaymentResult process(Order order) {
        return PaymentResult.approved(
                "Pagamento com cartão de crédito aprovado em ambiente simulado."
        );
    }
}
