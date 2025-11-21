package com.banco.command;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public final class SubmitPaymentOrderCommand {
    public final String externalId;
    public final String debtorIban;
    public final String creditorIban;
    public final BigDecimal amount;
    public final String currency;
    public final String remittanceInfo;
    public final LocalDate requestedExecutionDate;

    public SubmitPaymentOrderCommand(String externalId, String debtorIban, String creditorIban, BigDecimal amount, String currency, String remittanceInfo, LocalDate requestedExecutionDate) {
        this.externalId = Objects.requireNonNull(externalId);
        this.debtorIban = Objects.requireNonNull(debtorIban);
        this.creditorIban = Objects.requireNonNull(creditorIban);
        this.amount = Objects.requireNonNull(amount);
        this.currency = Objects.requireNonNull(currency);
        this.remittanceInfo = remittanceInfo;
        this.requestedExecutionDate = Objects.requireNonNull(requestedExecutionDate);
    }

}
