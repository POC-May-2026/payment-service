package com.example.paymentService.idempotency;

public record PaymentRequest(
        String accountId,
        Double amount) {
}
