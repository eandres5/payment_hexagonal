import com.banco.command.SubmitPaymentOrderCommand;
import com.banco.dto.PaymentOrderDto;
import com.banco.model.Money;
import com.banco.model.PaymentOrder;
import com.banco.ports.out.PaymentOrderRepository;
import com.banco.service.PaymentOrderApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;


import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class PaymentOrderApplicationServiceTest {

//    @Mock
//    private PaymentOrderRepository repository;
//    private PaymentOrderApplicationService service;
//
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//        service = new PaymentOrderApplicationService(repository);
//    }
//
//    @Test
//    void submitCreatesAndSavesPaymentOrder() {
//
//        when(repository.existsByExternalId("EXT-123")).thenReturn(false);
//        SubmitPaymentOrderCommand cmd = new SubmitPaymentOrderCommand(
//                "EXT-123",
//                "EC12DEBTOR",
//                "EC98CREDITOR",
//                new BigDecimal("150.75"),
//                "USD",
//                "Factura 001-123",
//                LocalDate.of(2025,10,31)
//        );
//
//        ArgumentCaptor<PaymentOrder> captor = ArgumentCaptor.forClass(PaymentOrder.class);
//        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
//        PaymentOrderDto dto = service.submit(cmd);
//        verify(repository, times(1)).save(captor.capture());
//        PaymentOrder saved = captor.getValue();
//
//        assertThat(saved.externalId()).isEqualTo("EXT-123");
//        assertThat(saved.amount().amount()).isEqualByComparingTo(new BigDecimal("150.75"));
//        assertThat(dto.externalId).isEqualTo("EXT-123");
//    }
//
//    @Test
//    void submitDuplicateExternalIdThrows() {
//        when(repository.existsByExternalId("EXT-123")).thenReturn(true);
//
//
//        SubmitPaymentOrderCommand cmd = new SubmitPaymentOrderCommand(
//                "EXT-123",
//                "EC12DEBTOR",
//                "EC98CREDITOR",
//                new BigDecimal("150.75"),
//                "USD",
//                "Factura 001-123",
//                LocalDate.of(2025,10,31)
//        );
//
//
//        try {
//            service.submit(cmd);
//        } catch (IllegalArgumentException e) {
//            assertThat(e.getMessage()).contains("externalId");
//        }
//        verify(repository, never()).save(any());
//    }
//
//    @Test
//    void getByIdReturnsDtoWhenFound() {
//        PaymentOrder order = PaymentOrder.builder()
//                .externalId("EXT-1")
//                .debtorIban("EC12DEBTOR")
//                .creditorIban("EC98CREDITOR")
//                .amount(new Money(new BigDecimal("100.00"), "USD"))
//                .requestedExecutionDate(LocalDate.now())
//                .build();
//
//        when(repository.findById(order.id())).thenReturn(Optional.of(order));
//        Optional<PaymentOrderDto> dto = service.getById(order.id());
//        assertThat(dto).isPresent();
//        assertThat(dto.get().externalId).isEqualTo("EXT-1");
//    }

}
