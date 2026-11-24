package com.kassa.kassa.customer;

import com.kassa.kassa.common.ResourceNotFoundException;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/customers")
public class CustomerController {

    private final CustomerRepository customers;

    public CustomerController(CustomerRepository customers) {
        this.customers = customers;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> create(
            @Valid @RequestBody CreateCustomerRequest request) {

        Customer customer = new Customer(request.name(), request.email());
        customers.save(customer);

        return ResponseEntity
                .created(URI.create("/v1/customers/" + customer.getId()))
                .body(CustomerResponse.from(customer));
    }

    @GetMapping("/{id}")
    public CustomerResponse get(@PathVariable String id) {
        return CustomerResponse.from(find(id));
    }

    @GetMapping
    public List<CustomerResponse> list() {
        return customers.findAll().stream()
                .map(CustomerResponse::from)
                .toList();
    }

    @PatchMapping("/{id}")
    @Transactional
    public CustomerResponse update(
            @PathVariable String id,
            @Valid @RequestBody UpdateCustomerRequest request) {

        Customer customer = find(id);
        customer.updateProfile(request.name(), request.email());
        return CustomerResponse.from(customer);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> close(@PathVariable String id) {
        find(id).close();
        return ResponseEntity.noContent().build();
    }

    private Customer find(String id) {
        return customers.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }
}