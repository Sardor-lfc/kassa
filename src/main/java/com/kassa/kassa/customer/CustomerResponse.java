package com.kassa.kassa.customer;

import java.time.Instant;

public record CustomerResponse(
        String id,
        String name,
        String email,
        String status,
        Instant createdAt,
        Instant updatedAt) {

    public static CustomerResponse from(Customer c) {
        return new CustomerResponse(
                c.getId(),
                c.getName(),
                c.getEmail(),
                c.getStatus().name().toLowerCase(),
                c.getCreatedAt(),
                c.getUpdatedAt());
    }
}