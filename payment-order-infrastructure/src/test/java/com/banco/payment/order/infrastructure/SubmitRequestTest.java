package com.banco.payment.order.infrastructure;

import com.banco.payment.order.infrastructure.adapter.dto.SubmitRequest;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class SubmitRequestTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void testValidSubmitRequest() {
        SubmitRequest req = new SubmitRequest(
                "EXT123",
                "IBAN1",
                "IBAN2",
                new BigDecimal("10.00"),
                "USD",
                "Pago test",
                LocalDate.now()
        );

        var violations = validator.validate(req);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testInvalidAmount() {
        SubmitRequest req = new SubmitRequest(
                "EXT123",
                "IBAN1",
                "IBAN2",
                new BigDecimal("0.00"),
                "USD",
                null,
                LocalDate.now()
        );

        var violations = validator.validate(req);
        assertFalse(violations.isEmpty());
    }

}
