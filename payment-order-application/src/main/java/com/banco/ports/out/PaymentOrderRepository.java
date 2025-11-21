package com.banco.ports.out;

import com.banco.model.PaymentOrder;
import com.banco.model.PaymentOrderId;

import java.util.Optional;

public interface PaymentOrderRepository {
    /**
     * Este metodo guarda una orden.
     *
     * @param order a guardar
     * @return PaymentOrder
     */
    PaymentOrder save(PaymentOrder order);

    /**
     * Este metodo obtiene una orden por id.
     *
     * @param id identificador de la orden a buscar
     * @return una entidad de PaymentOrder
     */
    Optional<PaymentOrder> findById(PaymentOrderId id);

    /**
     * Este metodo valida si existe una orden por id.
     *
     * @param externalId identificador de la orden a buscar
     * @return valor true o false
     */
    boolean existsByExternalId(String externalId);
}
