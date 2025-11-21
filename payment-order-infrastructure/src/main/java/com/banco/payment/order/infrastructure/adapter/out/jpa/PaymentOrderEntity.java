package com.banco.payment.order.infrastructure.adapter.out.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "payment_orders")
public class PaymentOrderEntity {

    @Id
    @Column(name = "id", nullable = false, length = 100)
    private String id;
    @Column(name = "external_id", nullable = false, unique = true)
    private String externalId;
    @Column(name = "debtor_iban", nullable = false)
    private String debtorIban;
    @Column(name = "creditor_iban", nullable = false)
    private String creditorIban;
    @Column(name = "amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;
    @Column(name = "currency", nullable = false, length = 3)
    private String currency;
    @Column(name = "remittance_info")
    private String remittanceInfo;
    @Column(name = "requested_execution_date")
    private LocalDate requestedExecutionDate;
    @Column(name = "status", length = 20)
    private String status;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "last_updated")
    private Instant lastUpdated;
}
