package com.banco.payment.order.infrastructure.adapter.in.web;

import com.banco.command.SubmitPaymentOrderCommand;
import com.banco.dto.PaymentOrderDto;
import com.banco.dto.PaymentOrderStatusDto;
import com.banco.model.PaymentOrderId;
import com.banco.payment.order.infrastructure.adapter.dto.SubmitRequest;
import com.banco.ports.in.GetPaymentOrderStatusUseCase;
import com.banco.ports.in.GetPaymentOrderUseCase;
import com.banco.ports.in.SubmitPaymentOrderUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/payment-initiation/payment-orders")
@Validated
public class PaymentOrderController {

    private final SubmitPaymentOrderUseCase submitUseCase;
    private final GetPaymentOrderUseCase getUseCase;
    private final GetPaymentOrderStatusUseCase statusUseCase;

    /**
     * Constructor de la clase controler.
     *
     * @param submitUseCase bean caso de uso para guardar
     * @param getUseCase    bean obtencion del caso de uso
     * @param statusUseCase bean para el caso de uso de tipo estado
     */
    public PaymentOrderController(final SubmitPaymentOrderUseCase submitUseCase,
                                  final GetPaymentOrderUseCase getUseCase,
                                  final GetPaymentOrderStatusUseCase statusUseCase) {
        this.submitUseCase = submitUseCase;
        this.getUseCase = getUseCase;
        this.statusUseCase = statusUseCase;
    }

    /**
     * Este metodo guarda un pago.
     *
     * @param req DTO con informacion para ser procesada
     * @return response entity de tipo PaymentOrderDto
     */
    @PostMapping
    public ResponseEntity<PaymentOrderDto> submit(@Valid @RequestBody final SubmitRequest req) {
        SubmitPaymentOrderCommand cmd = new SubmitPaymentOrderCommand(
                req.externalId(),
                req.debtorIban(),
                req.creditorIban(),
                req.amount(),
                req.currency(),
                req.remittanceInfo(),
                req.requestedExecutionDate()
        );

        PaymentOrderDto created = submitUseCase.submit(cmd);
        return ResponseEntity.created(URI.create("/payment-initiation/payment-orders/" + created.paymentOrderId))
                .body(created);
    }


    /**
     * Este metodo obtiene un pago por id.
     *
     * @param id identificador de pago
     * @return PaymentOrderDto con informacion de pago
     */
    @GetMapping("/{id}")
    public ResponseEntity<PaymentOrderDto> getById(@PathVariable("id") @NotBlank final String id) {
        Optional<PaymentOrderId> pid = Optional.of(PaymentOrderId.of(id));
        Optional<PaymentOrderDto> dto = getUseCase.getById(pid.get());
        return dto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    /**
     * Este meotdo obtiene un pago con su respectivo estado.
     *
     * @param id identificador de pago
     * @return PaymentOrderStatusDto con infomracion del pago
     */
    @GetMapping("/{id}/status")
    public ResponseEntity<PaymentOrderStatusDto> getStatus(@PathVariable("id") @NotBlank final String id) {
        Optional<PaymentOrderId> pid = Optional.of(PaymentOrderId.of(id));
        Optional<PaymentOrderStatusDto> dto = statusUseCase.getStatus(pid.get());
        return dto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
