package com.banco.service;

import com.banco.command.SubmitPaymentOrderCommand;
import com.banco.dto.PaymentOrderDto;
import com.banco.dto.PaymentOrderStatusDto;
import com.banco.model.Money;
import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;
import com.banco.model.PaymentOrderStatus;
import com.banco.ports.in.GetPaymentOrderStatusUseCase;
import com.banco.ports.in.GetPaymentOrderUseCase;
import com.banco.ports.in.SubmitPaymentOrderUseCase;
import com.banco.ports.out.PaymentOrderRepository;

import java.util.Optional;

public class PaymentOrderApplicationService implements SubmitPaymentOrderUseCase, GetPaymentOrderUseCase, GetPaymentOrderStatusUseCase {

    private final PaymentOrderRepository repository;

    public PaymentOrderApplicationService(final PaymentOrderRepository repository) {
        this.repository = repository;
    }

    /**
     * Este metodo guarda una orden de pago.
     *
     * @param command informacion del pago.
     * @return un dto de tipo PaymentOrderDto
     */
    @Override
    public PaymentOrderDto submit(final SubmitPaymentOrderCommand command) {
        if (repository.existsByExternalId(command.externalId)) {
            throw new IllegalArgumentException("Payment order with externalId already exists");
        }

        Money money = new Money(command.amount, command.currency);
        PaymentOrder order = PaymentOrder.builder()
                .externalId(command.externalId)
                .debtorIban(command.debtorIban)
                .creditorIban(command.creditorIban)
                .amount(money)
                .remittanceInfo(command.remittanceInfo)
                .requestedExecutionDate(command.requestedExecutionDate)
                .status(PaymentOrderStatus.PENDING)
                .build();


        PaymentOrder saved = repository.save(order);
        return toDto(saved);
    }


    /**
     * Este metodo obtiene una PaymentOrderDto por id.
     *
     * @param id de paymenta a buscar
     * @return un dto de tipo PaymentOrderDto
     */
    @Override
    public Optional<PaymentOrderDto> getById(final PaymentOrderId id) {
        return repository.findById(id).map(this::toDto);
    }


    /**
     * Este metodo obtiene el estado de un payment por id.
     *
     * @param id identificador de paymenta a buscar
     * @return un dto de tipo PaymentOrderStatusDto
     */
    @Override
    public Optional<PaymentOrderStatusDto> getStatus(final PaymentOrderId id) {
        return repository.findById(id).map(o -> {
            PaymentOrderStatusDto s = new PaymentOrderStatusDto();
            s.paymentOrderId = o.id().value();
            s.status = o.status().name();
            s.lastUpdate = o.lastUpdated();
            return s;
        });
    }


    private PaymentOrderDto toDto(final PaymentOrder o) {
        PaymentOrderDto dto = new PaymentOrderDto();
        dto.paymentOrderId = o.id().value();
        dto.externalId = o.externalId();
        dto.debtorIban = o.debtorIban();
        dto.creditorIban = o.creditorIban();
        dto.amount = o.amount().amount();
        dto.currency = o.amount().currency().getCurrencyCode();
        dto.remittanceInfo = o.remittanceInfo();
        dto.requestedExecutionDate = o.requestedExecutionDate();
        dto.status = o.status().name();
        dto.createdAt = o.createdAt();
        dto.lastUpdated = o.lastUpdated();
        return dto;
    }
}
