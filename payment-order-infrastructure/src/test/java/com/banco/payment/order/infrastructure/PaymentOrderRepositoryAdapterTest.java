package com.banco.payment.order.infrastructure;

import com.banco.model.Money;
import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;
import com.banco.model.PaymentOrderStatus;
import com.banco.payment.order.infrastructure.adapter.out.PaymentOrderEntityMapper;
import com.banco.payment.order.infrastructure.adapter.out.PaymentOrderRepositoryAdapter;
import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import com.banco.payment.order.infrastructure.adapter.out.jpa.SpringDataPaymentOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PaymentOrderRepositoryAdapterTest {

    private SpringDataPaymentOrderRepository springRepo;
    private PaymentOrderEntityMapper mapper;
    private PaymentOrderRepositoryAdapter adapter;

    @BeforeEach
    void setup() {
        springRepo = mock(SpringDataPaymentOrderRepository.class);
        mapper = spy(new PaymentOrderEntityMapper());
        adapter = new PaymentOrderRepositoryAdapter(springRepo, mapper);
    }

    @Test
    void testSave() {
        // Arrange domain
        PaymentOrder order = PaymentOrder.builder()
                .id(PaymentOrderId.of("ID1"))
                .externalId("EXT1")
                .debtorIban("DEBTOR")
                .creditorIban("CREDITOR")
                .amount(new Money(new BigDecimal("50.00"), "USD"))
                .remittanceInfo("Test")
                .requestedExecutionDate(LocalDate.now())
                .status(PaymentOrderStatus.PENDING)
                .createdAt(Instant.now())
                .lastUpdated(Instant.now())
                .build();

        PaymentOrderEntity savedEntity = mapper.toEntity(order);

        when(springRepo.save(any())).thenReturn(savedEntity);

        PaymentOrder result = adapter.save(order);

        ArgumentCaptor<PaymentOrderEntity> captor = ArgumentCaptor.forClass(PaymentOrderEntity.class);
        verify(springRepo).save(captor.capture());

        assertEquals("ID1", captor.getValue().getId());
        assertEquals(order.externalId(), result.externalId());
    }

    @Test
    void testFindById() {
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setId("ABC");
        entity.setExternalId("EXT-99");
        entity.setDebtorIban("IB1");
        entity.setCreditorIban("IB2");
        entity.setAmount(new BigDecimal("100.00"));
        entity.setCurrency("USD");
        entity.setRequestedExecutionDate(LocalDate.now());
        entity.setStatus("PENDING");
        entity.setCreatedAt(Instant.now());
        entity.setLastUpdated(Instant.now());

        when(springRepo.findById("ABC")).thenReturn(Optional.of(entity));

        Optional<PaymentOrder> result = adapter.findById(PaymentOrderId.of("ABC"));

        assertTrue(result.isPresent());
        assertEquals("EXT-99", result.get().externalId());
    }

    @Test
    void testExistsByExternalId() {
        when(springRepo.existsByExternalId("EXT1")).thenReturn(true);

        assertTrue(adapter.existsByExternalId("EXT1"));
    }
}
