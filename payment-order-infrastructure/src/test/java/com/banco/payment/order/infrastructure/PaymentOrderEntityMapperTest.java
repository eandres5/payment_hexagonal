package com.banco.payment.order.infrastructure;

import com.banco.model.Money;
import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;
import com.banco.model.PaymentOrderStatus;
import com.banco.payment.order.infrastructure.adapter.out.PaymentOrderEntityMapper;
import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentOrderEntityMapperTest {
    private final PaymentOrderEntityMapper mapper = new PaymentOrderEntityMapper();

    @Test
    void testToEntity() {
        // Arrange
        PaymentOrder order = PaymentOrder.builder()
                .id(PaymentOrderId.of("ABC123"))
                .externalId("EXT-8899")
                .debtorIban("EC-DEBTOR-123")
                .creditorIban("EC-CREDITOR-456")
                .amount(new Money(new BigDecimal("150.75"), "USD"))
                .remittanceInfo("Pago prueba")
                .requestedExecutionDate(LocalDate.of(2025, 12, 25))
                .status(PaymentOrderStatus.PENDING)
                .createdAt(Instant.now())
                .lastUpdated(Instant.now())
                .build();

        // Act
        PaymentOrderEntity entity = mapper.toEntity(order);

        // Assert
        assertEquals("ABC123", entity.getId());
        assertEquals("EXT-8899", entity.getExternalId());
        assertEquals("EC-DEBTOR-123", entity.getDebtorIban());
        assertEquals("EC-CREDITOR-456", entity.getCreditorIban());
        assertEquals(new BigDecimal("150.75"), entity.getAmount());
        assertEquals("USD", entity.getCurrency());
        assertEquals("Pago prueba", entity.getRemittanceInfo());
        assertEquals(LocalDate.of(2025, 12, 25), entity.getRequestedExecutionDate());
        assertEquals("PENDING", entity.getStatus());
        assertNotNull(entity.getCreatedAt());
        assertNotNull(entity.getLastUpdated());
    }

    @Test
    void testToDomain() {
        // Arrange
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setId("ZZZ999");
        entity.setExternalId("EXT-1234");
        entity.setDebtorIban("EC-DEBTOR-999");
        entity.setCreditorIban("EC-CREDITOR-888");
        entity.setAmount(new BigDecimal("250.99"));
        entity.setCurrency("EUR");
        entity.setRemittanceInfo("Pago desde entity");
        entity.setRequestedExecutionDate(LocalDate.of(2026, 1, 15));
        entity.setStatus("ACCEPTED");
        Instant now = Instant.now();
        entity.setCreatedAt(now);
        entity.setLastUpdated(now);

        PaymentOrder domain = mapper.toDomain(entity);

        assertEquals("ZZZ999", domain.id().value());
        assertEquals("EXT-1234", domain.externalId());
        assertEquals("EC-DEBTOR-999", domain.debtorIban());
        assertEquals("EC-CREDITOR-888", domain.creditorIban());
        assertEquals(new BigDecimal("250.99"), domain.amount().amount());
        assertEquals(Currency.getInstance("EUR"), domain.amount().currency());
        assertEquals("Pago desde entity", domain.remittanceInfo());
        assertEquals(LocalDate.of(2026, 1, 15), domain.requestedExecutionDate());
        assertEquals(PaymentOrderStatus.ACCEPTED, domain.status());
        assertEquals(now, domain.createdAt());
        assertEquals(now, domain.lastUpdated());
    }

}
