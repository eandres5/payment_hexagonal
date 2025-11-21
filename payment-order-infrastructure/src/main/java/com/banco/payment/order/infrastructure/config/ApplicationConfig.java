package com.banco.payment.order.infrastructure.config;

import com.banco.payment.order.infrastructure.adapter.out.PaymentOrderEntityMapper;
import com.banco.payment.order.infrastructure.adapter.out.PaymentOrderRepositoryAdapter;
import com.banco.payment.order.infrastructure.adapter.out.jpa.SpringDataPaymentOrderRepository;
import com.banco.ports.out.PaymentOrderRepository;
import com.banco.service.PaymentOrderApplicationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    /**
     * Bean de paymentOrderApplicationService.
     *
     * @param repository repositorio de PaymentOrderRepository
     * @return PaymentOrderApplicationService
     */
    @Bean
    public PaymentOrderApplicationService paymentOrderApplicationService(final PaymentOrderRepository repository) {
        return new PaymentOrderApplicationService(repository);
    }

    /**
     * Bean de paymentOrderRepository.
     *
     * @param springRepo repositorio de SpringDataPaymentOrderRepository
     * @param mapper     de PaymentOrderEntityMapper
     * @return PaymentOrderRepository
     */
    @Bean
    public PaymentOrderRepository paymentOrderRepository(final SpringDataPaymentOrderRepository springRepo,
                                                         final PaymentOrderEntityMapper mapper) {
        return new PaymentOrderRepositoryAdapter(springRepo, mapper);
    }
}
