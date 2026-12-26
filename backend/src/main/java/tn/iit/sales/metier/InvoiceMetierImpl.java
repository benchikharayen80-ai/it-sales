package tn.iit.sales.metier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.InvoiceDto;
import tn.iit.sales.dto.InvoiceRequest;
import tn.iit.sales.dto.LineDto;
import tn.iit.sales.dto.LineRequest;
import tn.iit.sales.entities.*;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.ClientRepository;
import tn.iit.sales.repository.CurrencyRepository;
import tn.iit.sales.repository.InvoiceRepository;
import tn.iit.sales.repository.ProductRepository;
import tn.iit.sales.entities.Currency;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class InvoiceMetierImpl implements InvoiceMetier {
    private final InvoiceRepository invoices;
    private final ClientRepository clients;
    private final CurrencyRepository currencies;
    private final ProductRepository products;

    public InvoiceMetierImpl(InvoiceRepository invoices, ClientRepository clients,
                             CurrencyRepository currencies, ProductRepository products) {
        this.invoices = invoices; this.clients = clients;
        this.currencies = currencies; this.products = products;
    }

    public List<InvoiceDto> findAll() {
        return invoices.findAll().stream().map(this::toDto).toList();
    }

    public InvoiceDto create(InvoiceRequest r) {
        Client client = clients.findById(r.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        Currency currency = currencies.findById(r.currencyId())
                .orElseThrow(() -> new ResourceNotFoundException("Currency not found"));
        Invoice invoice = new Invoice(null, LocalDate.now(), currency.getRateToBase(), client, currency);

        for (LineRequest l : r.lines()) {
            Product p = products.findById(l.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            if (p.getStockQuantity() < l.quantity())
                throw new ConflictException("Not enough stock for " + p.getName());
            p.setStockQuantity(p.getStockQuantity() - l.quantity());
            BigDecimal price = p.getPrice()
                    .divide(currency.getRateToBase(), 3, RoundingMode.HALF_UP);
            invoice.getLines().add(new InvoiceLine(l.quantity(), price, invoice, p));
        }
        invoices.save(invoice);
        invoice.setNumber(String.format("INV-%05d", invoice.getId()));
        return toDto(invoice);
    }

    public void delete(Long id) {
        Invoice i = invoices.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));
        if (!i.getPayments().isEmpty())
            throw new ConflictException("Invoice has payments");
        i.getLines().forEach(l -> l.getProduct()
                .setStockQuantity(l.getProduct().getStockQuantity() + l.getQuantity()));
        invoices.delete(i);
    }

    private InvoiceDto toDto(Invoice i) {
        BigDecimal total = i.getLines().stream()
                .map(l -> l.getUnitPrice().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal paid = i.getPayments().stream()
                .map(p -> p.getAmount().multiply(p.getExchangeRate()))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(i.getExchangeRate(), 3, RoundingMode.HALF_UP);
        BigDecimal remaining = total.subtract(paid).max(BigDecimal.ZERO);
        String status = remaining.signum() == 0 ? "PAID"
                : paid.signum() == 0 ? "UNPAID" : "PARTIAL";
        List<LineDto> lines = i.getLines().stream()
                .map(l -> new LineDto(l.getProduct().getName(), l.getQuantity(), l.getUnitPrice()))
                .toList();
        return new InvoiceDto(i.getId(), i.getNumber(), i.getDate().toString(),
                i.getClient().getId(), i.getClient().getName(), i.getCurrency().getCode(),
                total, paid, remaining, status, lines);
    }
}