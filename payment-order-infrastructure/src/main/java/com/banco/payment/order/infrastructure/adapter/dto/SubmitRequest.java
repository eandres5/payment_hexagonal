package com.banco.payment.order.infrastructure.adapter.dto;

import jakarta.validation.constraints.NotBlank;

public record SubmitRequest(
        @NotBlank String externalId,
        @NotBlank String debtorIban,
        @NotBlank String creditorIban,
        @jakarta.validation.constraints.DecimalMin("0.01") java.math.BigDecimal amount,
        @NotBlank String currency,
        String remittanceInfo,
        java.time.LocalDate requestedExecutionDate) { }