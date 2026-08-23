package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.PaymentMethod;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class PaymentStrategyResolverTest {

    @Test
    void shouldResolvePixStrategy() {
        var resolver = new PaymentStrategyResolver(List.of(
                new PixPaymentStrategy(),
                new CreditCardPaymentStrategy(),
                new BoletoPaymentStrategy()
        ));

        assertInstanceOf(PixPaymentStrategy.class, resolver.resolve(PaymentMethod.PIX));
    }

    @Test
    void shouldResolveCreditCardStrategy() {
        var resolver = new PaymentStrategyResolver(List.of(
                new PixPaymentStrategy(),
                new CreditCardPaymentStrategy(),
                new BoletoPaymentStrategy()
        ));

        assertInstanceOf(CreditCardPaymentStrategy.class, resolver.resolve(PaymentMethod.CREDIT_CARD));
    }
}
