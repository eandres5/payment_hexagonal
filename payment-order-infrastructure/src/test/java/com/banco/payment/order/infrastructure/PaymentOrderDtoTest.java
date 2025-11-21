package com.banco.payment.order.infrastructure;

import org.junit.jupiter.api.Test;
import org.openapitools.model.PaymentOrderDto;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentOrderDtoTest {

    @Test
    void testPaymentOrderDtoFields() {
        PaymentOrderDto dto = new PaymentOrderDto();
        dto.setPaymentOrderId("123");
        dto.setExternalId("EXT-001");
        dto.setDebtorIban("DE123");
        dto.setCreditorIban("CR456");
        dto.setCurrency("EUR");
        dto.setRemittanceInfo("Pago factura");
        dto.setRequestedExecutionDate(LocalDate.of(2025, 11, 21));
        dto.setStatus("PENDING");

        assertEquals("123", dto.getPaymentOrderId());
        assertEquals("EXT-001", dto.getExternalId());
        assertEquals("DE123", dto.getDebtorIban());
        assertEquals("CR456", dto.getCreditorIban());
        assertEquals("EUR", dto.getCurrency());
        assertEquals("Pago factura", dto.getRemittanceInfo());
        assertEquals(LocalDate.of(2025, 11, 21), dto.getRequestedExecutionDate());
        assertEquals("PENDING", dto.getStatus());
    }

}
