package com.bacelar.orderflow.payment;

public record PaymentResult(boolean approved, String message) {

    public static PaymentResult approved(String message) {
        return new PaymentResult(true, message);
    }
}
