package com.example.paymentService.idempotency;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> pay(
            @RequestHeader("Idempotency-Key") String key,
            @RequestBody PaymentRequest request)
            throws Exception {

        return ResponseEntity.ok(
                service.process(key, request));
    }
}
