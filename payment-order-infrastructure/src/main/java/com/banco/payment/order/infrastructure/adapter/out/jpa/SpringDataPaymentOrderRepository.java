package com.banco.payment.order.infrastructure.adapter.out.jpa;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataPaymentOrderRepository extends JpaRepository<PaymentOrderEntity, String> {

    /**
     * Este metodo obtiene un PaymentOrderEntity por externalId.
     *
     * @param externalId id de la entidad PaymentOrderEntity
     * @return PaymentOrderEntity encontrado por externalId
     */
    Optional<PaymentOrderEntity> findByExternalId(String externalId);

    /**
     * Este meotdo valida que exista un PaymentOrderEntity.
     *
     * @param externalId id de la entidad PaymentOrderEntity
     * @return booleano con valor de true o false
     */
    boolean existsByExternalId(String externalId);
}
