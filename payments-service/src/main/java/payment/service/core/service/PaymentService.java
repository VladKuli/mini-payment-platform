package payment.service.core.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import payment.service.domain.model.Payment;
import payment.service.web.response.PaymentResponse;

@Validated
public interface PaymentService {

    PaymentResponse createPayment(@NotBlank String userId, @NotNull double amount);

}

