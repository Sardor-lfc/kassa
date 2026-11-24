package com.kassa.kassa.account;

import com.kassa.kassa.common.Ids;
import jakarta.persistence.*;
import java.time.Instant;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String id;

    private String customerId;

    @JdbcTypeCode(SqlTypes.CHAR)
    private String currency;

    private long balance;

    @Enumerated(EnumType.STRING)
    private AccountStatus status;

    @Version
    private Long version;

    private Instant createdAt;
    private Instant updatedAt;

    protected Account() {
    }

    public Account(String customerId, String currency) {
        this.id = Ids.newId("acc");
        this.customerId = customerId;
        this.currency = currency;
        this.balance = 0;
        this.status = AccountStatus.ACTIVE;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void close() {
        this.status = AccountStatus.CLOSED;
        this.updatedAt = Instant.now();
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getCurrency() { return currency; }
    public long getBalance() { return balance; }
    public AccountStatus getStatus() { return status; }
    public Long getVersion() { return version; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}