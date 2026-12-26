package tn.iit.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.sales.entities.InvoiceLine;

public interface InvoiceLineRepository extends JpaRepository<InvoiceLine, Long> {
    boolean existsByProductId(Long productId);
}