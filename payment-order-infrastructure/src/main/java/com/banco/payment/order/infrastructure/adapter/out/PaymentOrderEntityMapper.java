package com.banco.payment.order.infrastructure.adapter.out;

import com.banco.model.Money;
import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;
import com.banco.model.PaymentOrderStatus;
import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentOrderEntityMapper {

    /**
     * Este metodo transforma una DTO a entidad.
     *
     * @param order DTO a transformar
     * @return PaymentOrderEntity
     */
    public PaymentOrderEntity toEntity(final PaymentOrder order) {
        PaymentOrderEntity e = new PaymentOrderEntity();
        e.setId(order.id().value());
        e.setExternalId(order.externalId());
        e.setDebtorIban(order.debtorIban());
        e.setCreditorIban(order.creditorIban());
        e.setAmount(order.amount().amount());
        e.setCurrency(order.amount().currency().getCurrencyCode());
        e.setRemittanceInfo(order.remittanceInfo());
        e.setRequestedExecutionDate(order.requestedExecutionDate());
        e.setStatus(order.status().name());
        e.setCreatedAt(order.createdAt());
        e.setLastUpdated(order.lastUpdated());
        return e;
    }


    /**
     * Este metodo transforma de un PaymentOrderEntity a un PaymentOrder.
     *
     * @param e PaymentOrderEntity
     * @return PaymentOrder entidad de la capa domain
     */
    public PaymentOrder toDomain(final PaymentOrderEntity e) {
        Money money = new Money(e.getAmount(), e.getCurrency());
        return PaymentOrder.builder()
                .id(PaymentOrderId.of(e.getId()))
                .externalId(e.getExternalId())
                .debtorIban(e.getDebtorIban())
                .creditorIban(e.getCreditorIban())
                .amount(money)
                .remittanceInfo(e.getRemittanceInfo())
                .requestedExecutionDate(e.getRequestedExecutionDate())
                .status(PaymentOrderStatus.valueOf(e.getStatus()))
                .createdAt(e.getCreatedAt())
                .lastUpdated(e.getLastUpdated())
                .build();
    }

}
