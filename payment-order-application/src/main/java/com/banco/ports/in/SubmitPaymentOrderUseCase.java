package com.banco.ports.in;


import com.banco.command.SubmitPaymentOrderCommand;
import com.banco.dto.PaymentOrderDto;

public interface SubmitPaymentOrderUseCase {

    /**
     * Este metodo guarda una orden de pago.
     *
     * @param command informacion del pago.
     * @return un dto de tipo PaymentOrderDto
     */
    PaymentOrderDto submit(SubmitPaymentOrderCommand command);
}
