package com.bacelar.orderflow.payment;

import com.bacelar.orderflow.domain.PaymentMethod;
import com.bacelar.orderflow.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class PaymentStrategyResolver {

    private final Map<PaymentMethod, PaymentStrategy> strategies;

    public PaymentStrategyResolver(List<PaymentStrategy> strategies) {
        this.strategies = new EnumMap<>(PaymentMethod.class);

        for (PaymentStrategy strategy : strategies) {
            PaymentStrategy previous = this.strategies.put(strategy.supportedMethod(), strategy);
            if (previous != null) {
                throw new IllegalStateException(
                        "Mais de uma estratégia registrada para " + strategy.supportedMethod()
                );
            }
        }
    }

    public PaymentStrategy resolve(PaymentMethod method) {
        PaymentStrategy strategy = strategies.get(method);

        if (strategy == null) {
            throw new BusinessException("Forma de pagamento não suportada: " + method);
        }

        return strategy;
    }
}
