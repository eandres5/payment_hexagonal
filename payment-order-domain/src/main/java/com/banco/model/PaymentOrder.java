package com.banco.model;


import com.banco.exception.DomainInvariantViolation;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

public final class PaymentOrder {

    private final PaymentOrderId id;
    private final String externalId;
    private final String debtorIban;
    private final String creditorIban;
    private final Money amount;
    private final String remittanceInfo;
    private final LocalDate requestedExecutionDate;
    private final PaymentOrderStatus status;
    private final Instant createdAt;
    private final Instant lastUpdated;

    private PaymentOrder(Builder b) {
        this.id = b.id;
        this.externalId = b.externalId;
        this.debtorIban = b.debtorIban;
        this.creditorIban = b.creditorIban;
        this.amount = b.amount;
        this.remittanceInfo = b.remittanceInfo;
        this.requestedExecutionDate = b.requestedExecutionDate;
        this.status = b.status;
        this.createdAt = b.createdAt;
        this.lastUpdated = b.lastUpdated;
    }

    public static Builder builder() { return new Builder(); }


    public PaymentOrderId id() { return id; }
    public String externalId() { return externalId; }
    public String debtorIban() { return debtorIban; }
    public String creditorIban() { return creditorIban; }
    public Money amount() { return amount; }
    public String remittanceInfo() { return remittanceInfo; }
    public LocalDate requestedExecutionDate() { return requestedExecutionDate; }
    public PaymentOrderStatus status() { return status; }
    public Instant createdAt() { return createdAt; }
    public Instant lastUpdated() { return lastUpdated; }


    public PaymentOrder accept() {
        return toBuilder().status(PaymentOrderStatus.ACCEPTED).lastUpdated(Instant.now()).build();
    }

    public PaymentOrder settle() {
        if (this.status != PaymentOrderStatus.ACCEPTED && this.status != PaymentOrderStatus.PENDING) {
            throw new DomainInvariantViolation("Only ACCEPTED or PENDING orders can be settled");
        }
        return toBuilder().status(PaymentOrderStatus.SETTLED).lastUpdated(Instant.now()).build();
    }


    public PaymentOrder reject(String reason) {
        Objects.requireNonNull(reason);
        return toBuilder().status(PaymentOrderStatus.REJECTED).lastUpdated(Instant.now()).build();
    }

    private Builder toBuilder() {
        return new Builder()
                .id(this.id)
                .externalId(this.externalId)
                .debtorIban(this.debtorIban)
                .creditorIban(this.creditorIban)
                .amount(this.amount)
                .remittanceInfo(this.remittanceInfo)
                .requestedExecutionDate(this.requestedExecutionDate)
                .status(this.status)
                .createdAt(this.createdAt)
                .lastUpdated(this.lastUpdated);
    }

    public static final class Builder {
        private PaymentOrderId id;
        private String externalId;
        private String debtorIban;
        private String creditorIban;
        private Money amount;
        private String remittanceInfo;
        private LocalDate requestedExecutionDate;
        private PaymentOrderStatus status = PaymentOrderStatus.PENDING;
        private Instant createdAt = Instant.now();
        private Instant lastUpdated = Instant.now();


        public Builder id(PaymentOrderId id) { this.id = id; return this; }
        public Builder externalId(String externalId) { this.externalId = externalId; return this; }
        public Builder debtorIban(String debtorIban) { this.debtorIban = debtorIban; return this; }
        public Builder creditorIban(String creditorIban) { this.creditorIban = creditorIban; return this; }
        public Builder amount(Money amount) { this.amount = amount; return this; }
        public Builder remittanceInfo(String remittanceInfo) { this.remittanceInfo = remittanceInfo; return this; }
        public Builder requestedExecutionDate(LocalDate requestedExecutionDate) { this.requestedExecutionDate = requestedExecutionDate; return this; }
        public Builder status(PaymentOrderStatus status) { this.status = status; return this; }
        public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }
        public Builder lastUpdated(Instant lastUpdated) { this.lastUpdated = lastUpdated; return this; }


        public PaymentOrder build() {
            validate();
            if (this.id == null) this.id = PaymentOrderId.generate();
            return new PaymentOrder(this);
        }


        private void validate() {
            if (externalId == null || externalId.isBlank()) throw new DomainInvariantViolation("externalId is required");
            if (debtorIban == null || debtorIban.isBlank()) throw new DomainInvariantViolation("debtorIban is required");
            if (creditorIban == null || creditorIban.isBlank()) throw new DomainInvariantViolation("creditorIban is required");
            if (amount == null) throw new DomainInvariantViolation("amount is required");
            if (requestedExecutionDate == null) throw new DomainInvariantViolation("requestedExecutionDate is required");
        }
    }

}
