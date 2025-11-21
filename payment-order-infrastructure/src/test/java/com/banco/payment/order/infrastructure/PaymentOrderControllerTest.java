package com.banco.payment.order.infrastructure;

import com.banco.ports.in.GetPaymentOrderStatusUseCase;
import com.banco.ports.in.GetPaymentOrderUseCase;
import com.banco.ports.in.SubmitPaymentOrderUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PaymentOrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SubmitPaymentOrderUseCase submitUseCase;

    @MockitoBean
    private GetPaymentOrderUseCase getUseCase;

    @MockitoBean
    private GetPaymentOrderStatusUseCase statusUseCase;

    @Test
    void submit_shouldFail_whenMissingFields() throws Exception {

        // Missing required field externalId
        String jsonBody = """
                {
                  "debtorIban": "IBAN1",
                  "creditorIban": "IBAN2",
                  "amount": 100.0,
                  "currency": "USD",
                  "remittanceInfo": "Pago",
                  "requestedExecutionDate": "2025-01-15"
                }
                """;

        mockMvc.perform(post("/payment-initiation/payment-orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getById_shouldReturnNotFound_whenMissing() throws Exception {

        when(getUseCase.getById(any())).thenReturn(Optional.empty());

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-404"))
                .andExpect(status().isNotFound());
    }


    @Test
    void getStatus_shouldReturnNotFound_whenMissing() throws Exception {

        when(statusUseCase.getStatus(any())).thenReturn(Optional.empty());

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-888/status"))
                .andExpect(status().isNotFound());
    }
}
