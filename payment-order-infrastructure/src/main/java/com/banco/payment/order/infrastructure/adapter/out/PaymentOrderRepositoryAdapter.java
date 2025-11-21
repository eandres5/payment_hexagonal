package com.banco.payment.order.infrastructure.adapter.out;

import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;
import com.banco.payment.order.infrastructure.adapter.out.jpa.PaymentOrderEntity;
import com.banco.payment.order.infrastructure.adapter.out.jpa.SpringDataPaymentOrderRepository;
import com.banco.ports.out.PaymentOrderRepository;


import java.util.Optional;

public class PaymentOrderRepositoryAdapter implements PaymentOrderRepository {

    private final SpringDataPaymentOrderRepository repository;
    private final PaymentOrderEntityMapper mapper;

    /**
     * Constructor de la clase PaymentOrderRepositoryAdapter.
     *
     * @param repository repositorio de SpringDataPaymentOrderRepository
     * @param mapper     inyeccion de PaymentOrderEntityMapper
     */
    public PaymentOrderRepositoryAdapter(final SpringDataPaymentOrderRepository repository,
                                         final PaymentOrderEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Este metodo guarda un PaymentOrderEntity.
     *
     * @param order paymet a guardar
     * @return PaymentOrder
     */
    @Override
    public PaymentOrder save(final PaymentOrder order) {
        PaymentOrderEntity entity = mapper.toEntity(order);
        PaymentOrderEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Este metodo busca un PaymentOrder por id.
     *
     * @param id identifiacion de PaymentOrderId
     * @return PaymentOrder encontrado por id
     */
    @Override
    public Optional<PaymentOrder> findById(final PaymentOrderId id) {
        return repository.findById(id.value()).map(mapper::toDomain);
    }

    /**
     * Este metodo verifica si exite un PaymentOrderEntity.
     *
     * @param externalId identificador de PaymentOrderEntity
     * @return valor true o false
     */
    @Override
    public boolean existsByExternalId(final String externalId) {
        return repository.existsByExternalId(externalId);
    }
}
