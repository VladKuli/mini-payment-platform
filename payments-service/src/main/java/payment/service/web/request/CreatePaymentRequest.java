package payment.service.web.request;

import lombok.Data;

@Data
public class CreatePaymentRequest {
    private String userId;
    private double amount;

}
