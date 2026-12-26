package tn.iit.sales.metier;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.CurrencyDto;
import tn.iit.sales.entities.Currency;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.CurrencyRepository;
import tn.iit.sales.repository.InvoiceRepository;
import tn.iit.sales.repository.PaymentRepository;

import java.util.List;

@Service
@Transactional
public class CurrencyMetierImpl implements CurrencyMetier {
    private final CurrencyRepository currencies;
    private final InvoiceRepository invoices;
    private final PaymentRepository payments;

    public CurrencyMetierImpl(CurrencyRepository currencies, InvoiceRepository invoices,
                              PaymentRepository payments) {
        this.currencies = currencies; this.invoices = invoices; this.payments = payments;
    }

    public List<CurrencyDto> findAll() {
        return currencies.findAll().stream().map(this::toDto).toList();
    }
    public CurrencyDto create(CurrencyDto d) {
        if (currencies.existsByCodeIgnoreCase(d.code()))
            throw new ConflictException("Currency already exists");
        return toDto(currencies.save(new Currency(d.code().toUpperCase(), d.rateToBase())));
    }
    public CurrencyDto update(Long id, CurrencyDto d) {
        Currency c = get(id);
        if (currencies.existsByCodeIgnoreCaseAndIdNot(d.code(), id))
            throw new ConflictException("Currency already exists");
        c.setCode(d.code().toUpperCase());
        c.setRateToBase(d.rateToBase());
        return toDto(c);
    }
    public void delete(Long id) {
        Currency c = get(id);
        if (invoices.existsByCurrencyId(id) || payments.existsByCurrencyId(id))
            throw new ConflictException("Currency is in use");
        currencies.delete(c);
    }
    private Currency get(Long id) {
        return currencies.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Currency " + id + " not found"));
    }
    private CurrencyDto toDto(Currency c) {
        return new CurrencyDto(c.getId(), c.getCode(), c.getRateToBase());
    }
}