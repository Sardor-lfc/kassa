package com.kassa.kassa.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateCustomerRequest(
        @Size(min = 1, max = 200) String name,
        @Email @Size(max = 320) String email) {
}