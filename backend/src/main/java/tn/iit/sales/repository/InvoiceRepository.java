package tn.iit.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.sales.entities.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    boolean existsByClientId(Long clientId);
    boolean existsByCurrencyId(Long currencyId);
}