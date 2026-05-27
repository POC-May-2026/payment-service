package com.example.paymentService.idempotency;

public record PaymentResponse(
        String paymentId,
        String status) {
}
