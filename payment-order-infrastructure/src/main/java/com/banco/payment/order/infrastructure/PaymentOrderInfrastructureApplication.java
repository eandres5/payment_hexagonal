package com.banco.payment.order.infrastructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SuppressWarnings("checkstyle:hideutilityclassconstructor")
@SpringBootApplication(scanBasePackages = "com.banco")
public class PaymentOrderInfrastructureApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentOrderInfrastructureApplication.class, args);
    }

}
