package com.banco.model;

import java.util.Objects;
import java.util.UUID;

public class PaymentOrderId {

    private final String value;


    private PaymentOrderId(final String value) {
        this.value = value;
    }


    public static PaymentOrderId generate() {
        return new PaymentOrderId("PO-" + UUID.randomUUID());
    }


    public static PaymentOrderId of(final String value) {
        Objects.requireNonNull(value, "paymentOrderId is required");
        return new PaymentOrderId(value);
    }


    public String value() {
        return value;
    }


    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PaymentOrderId that = (PaymentOrderId) o;
        return value.equals(that.value);
    }


    @Override
    public int hashCode() {
        return Objects.hash(value);
    }


    @Override
    public String toString() {
        return value;
    }

}
