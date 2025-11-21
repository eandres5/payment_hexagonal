package com.banco.ports.in;

import com.banco.dto.PaymentOrderDto;
import com.banco.model.PaymentOrderId;

import java.util.Optional;

public interface GetPaymentOrderUseCase {

    /**
     * Este metodo obtiene una PaymentOrderDto por id.
     *
     * @param id de paymenta a buscar
     * @return un dto de tipo PaymentOrderDto
     */
    Optional<PaymentOrderDto> getById(PaymentOrderId id);

}
