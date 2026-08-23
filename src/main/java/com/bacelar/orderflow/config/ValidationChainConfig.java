package com.bacelar.orderflow.config;

import com.bacelar.orderflow.validation.CustomerValidationHandler;
import com.bacelar.orderflow.validation.ItemsValidationHandler;
import com.bacelar.orderflow.validation.OrderValidationHandler;
import com.bacelar.orderflow.validation.StockValidationHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ValidationChainConfig {

    @Bean("orderValidationChain")
    public OrderValidationHandler orderValidationChain() {
        var customerValidation = new CustomerValidationHandler();
        var itemsValidation = new ItemsValidationHandler();
        var stockValidation = new StockValidationHandler();

        customerValidation
                .linkWith(itemsValidation)
                .linkWith(stockValidation);

        return customerValidation;
    }
}
