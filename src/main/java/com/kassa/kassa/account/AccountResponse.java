package com.kassa.kassa.account;

import com.kassa.kassa.common.Money;
import java.time.Instant;

public record AccountResponse(
        String id,
        String customerId,
        Money balance,
        String status,
        Instant createdAt,
        Instant updatedAt) {

    public static AccountResponse from(Account a) {
        return new AccountResponse(
                a.getId(),
                a.getCustomerId(),
                new Money(a.getBalance(), a.getCurrency()),
                a.getStatus().name().toLowerCase(),
                a.getCreatedAt(),
                a.getUpdatedAt());
    }
}