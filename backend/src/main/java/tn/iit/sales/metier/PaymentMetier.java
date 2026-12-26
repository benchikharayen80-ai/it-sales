package tn.iit.sales.metier;

import tn.iit.sales.dto.PaymentDto;
import tn.iit.sales.dto.PaymentRequest;

import java.util.List;

public interface PaymentMetier {
    List<PaymentDto> findAll();
    PaymentDto create(PaymentRequest request);
    void delete(Long id);
}