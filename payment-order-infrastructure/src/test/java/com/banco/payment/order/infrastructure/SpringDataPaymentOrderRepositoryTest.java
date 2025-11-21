package com.banco.payment.order.infrastructure;

import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import com.banco.payment.order.infrastructure.adapter.out.jpa.SpringDataPaymentOrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class SpringDataPaymentOrderRepositoryTest {

    @Autowired
    private SpringDataPaymentOrderRepository repository;

    private PaymentOrderEntity buildEntity() {
        PaymentOrderEntity e = new PaymentOrderEntity();
        e.setId("PO-0001");
        e.setExternalId("EXT-123");
        e.setDebtorIban("ES9820385778983000760236");
        e.setCreditorIban("ES9820385778983000769999");
        e.setAmount(new BigDecimal("100.50"));
        e.setCurrency("EUR");
        e.setRemittanceInfo("Pago factura");
        e.setRequestedExecutionDate(LocalDate.now());
        e.setStatus("PENDING");
        e.setCreatedAt(Instant.now());
        e.setLastUpdated(Instant.now());
        return e;
    }

    @Test
    void testFindByExternalId() {
        PaymentOrderEntity entity = buildEntity();
        repository.save(entity);

        var result = repository.findByExternalId("EXT-123");

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo("PO-0001");
    }

    @Test
    void testExistsByExternalIdTrue() {
        PaymentOrderEntity entity = buildEntity();
        repository.save(entity);

        boolean exists = repository.existsByExternalId("EXT-123");

        assertThat(exists).isTrue();
    }

    @Test
    void testExistsByExternalIdFalse() {
        boolean exists = repository.existsByExternalId("NO-EXISTE");

        assertThat(exists).isFalse();
    }
}
