package com.banco.model;


import com.banco.exception.DomainInvariantViolation;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public class Money {
    private final BigDecimal amount;
    private final Currency currency;


    public Money(BigDecimal amount, String currencyCode) {
        Objects.requireNonNull(amount, "amount is required");
        Objects.requireNonNull(currencyCode, "currency is required");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainInvariantViolation("Amount must be greater than zero");
        }
        this.amount = amount;
        this.currency = Currency.getInstance(currencyCode);
    }


    public BigDecimal amount() { return amount; }
    public Currency currency() { return currency; }


    public Money withAmount(BigDecimal newAmount) {
        return new Money(newAmount, currency.getCurrencyCode());
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money money = (Money) o;
        return amount.equals(money.amount) && currency.equals(money.currency);
    }


    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }
}
