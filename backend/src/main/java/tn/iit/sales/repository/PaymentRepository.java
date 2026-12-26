package tn.iit.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.sales.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    boolean existsByCurrencyId(Long currencyId);
}