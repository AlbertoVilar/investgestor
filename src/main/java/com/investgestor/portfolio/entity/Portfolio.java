package com.investgestor.portfolio.entity;

import com.investgestor.user.entity.UserAccount;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "portfolio")
public class Portfolio {
    @Id
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_user_id", nullable = false)
    private UserAccount owner;
    @Column(nullable = false, length = 80)
    private String name;
    @Column(name = "base_currency", nullable = false, length = 3)
    private String baseCurrency;
    @Column(nullable = false, length = 20)
    private String status;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Portfolio() {}

    public Portfolio(UserAccount owner, String name, String baseCurrency) {
        this.owner = owner;
        this.name = name;
        this.baseCurrency = baseCurrency;
        this.status = "ACTIVE";
    }

    @PrePersist
    void prepareForInsert() {
        if (id == null) id = UUID.randomUUID();
        if (createdAt == null) createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UserAccount getOwner() { return owner; }
    public String getName() { return name; }
    public String getBaseCurrency() { return baseCurrency; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
