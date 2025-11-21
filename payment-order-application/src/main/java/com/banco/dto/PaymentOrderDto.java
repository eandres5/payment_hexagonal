package com.banco.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public final class PaymentOrderDto {
    public String paymentOrderId;
    public String externalId;
    public String debtorIban;
    public String creditorIban;
    public BigDecimal amount;
    public String currency;
    public String remittanceInfo;
    public LocalDate requestedExecutionDate;
    public String status;
    public Instant createdAt;
    public Instant lastUpdated;
}
