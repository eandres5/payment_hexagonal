package com.banco.payment.order.infrastructure;

import com.banco.command.SubmitPaymentOrderCommand;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class SubmitPaymentOrderCommandTest {

    @Test
    void testSubmitPaymentOrderCommandCreation() {
        SubmitPaymentOrderCommand cmd = new SubmitPaymentOrderCommand(
                "EXT-001",
                "DE123",
                "CR456",
                BigDecimal.valueOf(500.75),
                "USD",
                "Pago servicios",
                LocalDate.of(2025, 11, 25)
        );

        assertEquals("EXT-001", cmd.externalId);
        assertEquals("DE123", cmd.debtorIban);
        assertEquals("CR456", cmd.creditorIban);
        assertEquals(BigDecimal.valueOf(500.75), cmd.amount);
        assertEquals("USD", cmd.currency);
        assertEquals("Pago servicios", cmd.remittanceInfo);
        assertEquals(LocalDate.of(2025, 11, 25), cmd.requestedExecutionDate);
    }

    @Test
    void testSubmitPaymentOrderCommandNullValues() {
        assertThrows(NullPointerException.class, () ->
                new SubmitPaymentOrderCommand(null, "DE123", "CR456", BigDecimal.ONE, "USD", null, LocalDate.now())
        );
    }

}
