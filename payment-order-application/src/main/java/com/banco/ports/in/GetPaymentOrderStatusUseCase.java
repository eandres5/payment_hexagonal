package com.banco.ports.in;

import com.banco.dto.PaymentOrderStatusDto;
import com.banco.model.PaymentOrderId;

import java.util.Optional;

public interface GetPaymentOrderStatusUseCase {

    /**
     * Este metodo obtiene el estado de un payment por id.
     *
     * @param id identificador de paymenta a buscar
     * @return un dto de tipo PaymentOrderStatusDto
     */
    Optional<PaymentOrderStatusDto> getStatus(PaymentOrderId id);
}
