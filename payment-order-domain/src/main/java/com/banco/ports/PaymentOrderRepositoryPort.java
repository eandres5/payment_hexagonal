package com.banco.ports;

import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;

import java.util.Optional;

public interface PaymentOrderRepositoryPort {

    /**
     * Este metodfo guarda una PaymentOrder.
     *
     * @param order entidad de tipo PaymentOrder
     * @return una entidad de tipo PaymentOrder
     */
    PaymentOrder save(PaymentOrder order);

    /**
     * Este metodo busca una PaymentOrder por id.
     *
     * @param id identificador de PaymentOrder
     * @return una entidad de tipo PaymentOrder
     */
    Optional<PaymentOrder> findById(PaymentOrderId id);

    /**
     * Este metodo validad si eciste una entidad PaymentOrder por externalId.
     *
     * @param externalId id de la entidad PaymentOrder
     * @return valor true o false
     */
    boolean existsByExternalId(String externalId);

}
