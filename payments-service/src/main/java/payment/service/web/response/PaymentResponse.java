package payment.service.web.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class PaymentResponse {

    @NotNull
    private Long id;

    @NotBlank
    private String userId;

    @Positive
    private BigDecimal amount;

    @NotBlank
    private String status;

}
