package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.domain.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class PixPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod supportedMethod() {
        return PaymentMethod.PIX;
    }

    @Override
    public PaymentResult process(Order order) {
        return PaymentResult.approved(
                "Pagamento PIX aprovado. QR Code simulado gerado para o pedido."
        );
    }
}
