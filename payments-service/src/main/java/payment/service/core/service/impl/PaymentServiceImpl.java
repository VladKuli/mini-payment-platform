package payment.service.core.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import payment.service.domain.enums.PaymentStatus;
import payment.service.domain.model.Payment;
import payment.service.core.repository.PaymentRepository;
import payment.service.core.service.PaymentService;
import payment.service.web.response.PaymentResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    public PaymentResponse createPayment(String userId, double amount) {
        Payment payment = new Payment();
        payment.setUserId(userId);
        payment.setAmount(BigDecimal.valueOf(amount));
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(OffsetDateTime.from(LocalDateTime.now()));

        Payment saved = paymentRepository.save(payment);

        //TODO add kafka event

        return PaymentResponse.builder()
                .id(saved.getId())
                .userId(saved.getUserId())
                .amount(saved.getAmount())
                .status(saved.getStatus().name())
                .build();
    }

}
