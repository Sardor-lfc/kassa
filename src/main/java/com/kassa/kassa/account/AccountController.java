package com.kassa.kassa.account;

import com.kassa.kassa.common.ResourceNotFoundException;
import com.kassa.kassa.customer.CustomerRepository;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private final AccountRepository accounts;
    private final CustomerRepository customers;

    public AccountController(AccountRepository accounts, CustomerRepository customers) {
        this.accounts = accounts;
        this.customers = customers;
    }

    @PostMapping("/v1/customers/{customerId}/accounts")
    public ResponseEntity<AccountResponse> create(
            @PathVariable String customerId,
            @Valid @RequestBody CreateAccountRequest request) {

        requireCustomer(customerId);

        Account account = new Account(customerId, request.currency());
        accounts.save(account);

        return ResponseEntity
                .created(URI.create("/v1/accounts/" + account.getId()))
                .body(AccountResponse.from(account));
    }

    @GetMapping("/v1/customers/{customerId}/accounts")
    public List<AccountResponse> listForCustomer(@PathVariable String customerId) {
        requireCustomer(customerId);
        return accounts.findByCustomerId(customerId).stream()
                .map(AccountResponse::from)
                .toList();
    }

    @GetMapping("/v1/accounts/{id}")
    public AccountResponse get(@PathVariable String id) {
        return AccountResponse.from(find(id));
    }

    @DeleteMapping("/v1/accounts/{id}")
    @Transactional
    public ResponseEntity<Void> close(@PathVariable String id) {
        find(id).close();
        return ResponseEntity.noContent().build();
    }

    private void requireCustomer(String customerId) {
        if (!customers.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found");
        }
    }

    private Account find(String id) {
        return accounts.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    }
}