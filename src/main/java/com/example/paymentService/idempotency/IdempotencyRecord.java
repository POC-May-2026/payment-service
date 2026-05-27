package com.example.paymentService.idempotency;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "idempotency_record")
@Data
public class IdempotencyRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "idempotency_key", unique = true, nullable = false)
    private String idempotencyKey;

    @Lob
    @Column(name = "response_body")
    private String responseBody;
}