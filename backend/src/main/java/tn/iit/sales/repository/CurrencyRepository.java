package tn.iit.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.sales.entities.Currency;

public interface CurrencyRepository extends JpaRepository<Currency, Long> {
    boolean existsByCodeIgnoreCase(String code);
    boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id);
}