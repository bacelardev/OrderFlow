package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.domain.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class BoletoPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod supportedMethod() {
        return PaymentMethod.BOLETO;
    }

    @Override
    public PaymentResult process(Order order) {
        return PaymentResult.approved(
                "Boleto simulado emitido e pedido liberado para fins de demonstração."
        );
    }
}
