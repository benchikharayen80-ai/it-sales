package tn.iit.sales.metier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.PaymentDto;
import tn.iit.sales.dto.PaymentRequest;
import tn.iit.sales.entities.Currency;
import tn.iit.sales.entities.Invoice;
import tn.iit.sales.entities.Payment;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.CurrencyRepository;
import tn.iit.sales.repository.InvoiceRepository;
import tn.iit.sales.repository.PaymentRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class PaymentMetierImpl implements PaymentMetier {
    private final PaymentRepository payments;
    private final InvoiceRepository invoices;
    private final CurrencyRepository currencies;

    public PaymentMetierImpl(PaymentRepository payments, InvoiceRepository invoices,
                             CurrencyRepository currencies) {
        this.payments = payments; this.invoices = invoices; this.currencies = currencies;
    }

    public List<PaymentDto> findAll() {
        return payments.findAll().stream().map(this::toDto).toList();
    }

    public PaymentDto create(PaymentRequest r) {
        Invoice invoice = invoices.findById(r.invoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));
        Currency currency = currencies.findById(r.currencyId())
                .orElseThrow(() -> new ResourceNotFoundException("Currency not found"));

        BigDecimal total = invoice.getLines().stream()
                .map(l -> l.getUnitPrice().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal paid = invoice.getPayments().stream()
                .map(p -> p.getAmount().multiply(p.getExchangeRate()))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(invoice.getExchangeRate(), 3, RoundingMode.HALF_UP);
        BigDecimal converted = r.amount().multiply(currency.getRateToBase())
                .divide(invoice.getExchangeRate(), 3, RoundingMode.HALF_UP);
        if (converted.compareTo(total.subtract(paid)) > 0)
            throw new ConflictException("Amount is more than what remains to pay");

        Payment payment = new Payment(LocalDate.now(), r.amount(), currency.getRateToBase(),
                r.method(), invoice, currency);
        return toDto(payments.save(payment));
    }

    public void delete(Long id) {
        Payment p = payments.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
        payments.delete(p);
    }

    private PaymentDto toDto(Payment p) {
        return new PaymentDto(p.getId(), p.getDate().toString(), p.getInvoice().getNumber(),
                p.getInvoice().getClient().getName(), p.getAmount(),
                p.getCurrency().getCode(), p.getMethod().name());
    }
}