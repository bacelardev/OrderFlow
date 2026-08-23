package com.bacelar.orderflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patterns")
public class PatternsController {

    @GetMapping
    public List<Map<String, String>> patterns() {
        return List.of(
                Map.of(
                        "pattern", "Strategy",
                        "usage", "Seleciona a regra de pagamento de acordo com PIX, cartão ou boleto."
                ),
                Map.of(
                        "pattern", "Chain of Responsibility",
                        "usage", "Executa validações do pedido em sequência sem concentrar todas as regras no service."
                ),
                Map.of(
                        "pattern", "Singleton",
                        "usage", "Os services, controllers e strategies são beans singleton por padrão no Spring Container."
                )
        );
    }
}
