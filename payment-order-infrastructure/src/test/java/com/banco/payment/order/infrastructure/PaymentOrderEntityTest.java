package com.banco.payment.order.infrastructure;

import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentOrderEntityTest {

    @Test
    void testPaymentOrderEntitySettersAndGetters() {

        PaymentOrderEntity entity = new PaymentOrderEntity();

        String id = "123";
        String externalId = "EXT-999";
        String debtorIban = "EC12345DEBTOR";
        String creditorIban = "EC67890CREDITOR";
        BigDecimal amount = new BigDecimal("100.50");
        String currency = "USD";
        String remittanceInfo = "Pago de prueba";
        LocalDate executionDate = LocalDate.now();
        String status = "PENDING";
        Instant now = Instant.now();

        // Set values
        entity.setId(id);
        entity.setExternalId(externalId);
        entity.setDebtorIban(debtorIban);
        entity.setCreditorIban(creditorIban);
        entity.setAmount(amount);
        entity.setCurrency(currency);
        entity.setRemittanceInfo(remittanceInfo);
        entity.setRequestedExecutionDate(executionDate);
        entity.setStatus(status);
        entity.setCreatedAt(now);
        entity.setLastUpdated(now);

        // Assertions
        assertEquals(id, entity.getId());
        assertEquals(externalId, entity.getExternalId());
        assertEquals(debtorIban, entity.getDebtorIban());
        assertEquals(creditorIban, entity.getCreditorIban());
        assertEquals(amount, entity.getAmount());
        assertEquals(currency, entity.getCurrency());
        assertEquals(remittanceInfo, entity.getRemittanceInfo());
        assertEquals(executionDate, entity.getRequestedExecutionDate());
        assertEquals(status, entity.getStatus());
        assertEquals(now, entity.getCreatedAt());
        assertEquals(now, entity.getLastUpdated());
    }

}
