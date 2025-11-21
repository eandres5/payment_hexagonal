package com.banco.payment.order.infrastructure;

import org.junit.jupiter.api.Test;
import org.openapitools.model.PaymentOrderStatusDto;


import static org.junit.jupiter.api.Assertions.*;

public class PaymentOrderStatusDtoTest {

    @Test
    void testPaymentOrderStatusDtoFields() {
        PaymentOrderStatusDto dto = new PaymentOrderStatusDto();
        dto.setPaymentOrderId("123");
        dto.setStatus("COMPLETED");

        assertEquals("123", dto.getPaymentOrderId());
        assertEquals("COMPLETED", dto.getStatus());
    }

}
