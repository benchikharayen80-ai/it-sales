package tn.iit.sales.metier;

import tn.iit.sales.dto.InvoiceDto;
import tn.iit.sales.dto.InvoiceRequest;

import java.util.List;

public interface InvoiceMetier {
    List<InvoiceDto> findAll();
    InvoiceDto create(InvoiceRequest request);
    void delete(Long id);
}