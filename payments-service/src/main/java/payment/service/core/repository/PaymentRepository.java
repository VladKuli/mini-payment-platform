package payment.service.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import payment.service.domain.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
