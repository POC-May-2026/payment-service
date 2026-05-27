package com.example.paymentService.idempotency;

import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final IdempotencyRepository repo;
    private final ObjectMapper mapper;

    public PaymentService(IdempotencyRepository repo,
                          ObjectMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public PaymentResponse process(
            String key,
            PaymentRequest request) throws Exception {

        // 1. check duplicate
        Optional<IdempotencyRecord> existing =
                repo.findByIdempotencyKey(key);

        if (existing.isPresent()) {
            return mapper.readValue(
                    existing.get().getResponseBody(),
                    PaymentResponse.class);
        }

        // 2. actual business logic
        PaymentResponse response =
                new PaymentResponse(
                        UUID.randomUUID().toString(),
                        "SUCCESS");

        // 3. save response
        IdempotencyRecord record =
                new IdempotencyRecord();

        record.setIdempotencyKey(key);
        record.setResponseBody(
                mapper.writeValueAsString(response));

        repo.save(record);

        return response;
    }
}
