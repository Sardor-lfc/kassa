package com.kassa.kassa.customer;

import com.kassa.kassa.common.Ids;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    private String id;

    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @Version
    private Long version;

    private Instant createdAt;
    private Instant updatedAt;

    protected Customer() {
    }

    public Customer(String name, String email) {
        this.id = Ids.newId("cus");
        this.name = name;
        this.email = email;
        this.status = CustomerStatus.ACTIVE;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void updateProfile(String name, String email) {
        if (name != null) this.name = name;
        if (email != null) this.email = email;
        this.updatedAt = Instant.now();
    }

    public void close() {
        this.status = CustomerStatus.CLOSED;
        this.updatedAt = Instant.now();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public CustomerStatus getStatus() { return status; }
    public Long getVersion() { return version; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}