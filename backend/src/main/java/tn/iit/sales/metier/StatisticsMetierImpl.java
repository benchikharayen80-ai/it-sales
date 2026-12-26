package tn.iit.sales.metier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.ClientStatsDto;
import tn.iit.sales.dto.ClientSummaryDto;
import tn.iit.sales.dto.FinancialStatsDto;
import tn.iit.sales.dto.ProductSalesDto;
import tn.iit.sales.entities.Invoice;
import tn.iit.sales.entities.InvoiceLine;
import tn.iit.sales.entities.Product;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.ClientRepository;
import tn.iit.sales.repository.InvoiceRepository;
import tn.iit.sales.repository.ProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class StatisticsMetierImpl implements StatisticsMetier {
    private final InvoiceRepository invoices;
    private final ClientRepository clients;
    private final ProductRepository products;

    public StatisticsMetierImpl(InvoiceRepository invoices, ClientRepository clients,
                                ProductRepository products) {
        this.invoices = invoices; this.clients = clients; this.products = products;
    }

    public ClientStatsDto clientStats(Long clientId) {
        if (!clients.existsById(clientId))
            throw new ResourceNotFoundException("Client not found");
        List<Invoice> list = invoices.findAll().stream()
                .filter(i -> i.getClient().getId().equals(clientId)).toList();
        long paid = list.stream().filter(i -> remaining(i).signum() == 0).count();
        return new ClientStatsDto(sum(list, this::total), sum(list, this::remaining),
                paid, list.size() - paid, sales(list));
    }

    public List<ClientSummaryDto> loyalClients() {
        return summaries().stream()
                .sorted(Comparator.comparingLong(ClientSummaryDto::invoiceCount)
                        .thenComparing(ClientSummaryDto::revenue).reversed())
                .limit(5).toList();
    }

    public List<ProductSalesDto> bestProducts(Integer year) {
        return sales(invoices.findAll().stream()
                .filter(i -> year == null || i.getDate().getYear() == year).toList());
    }

    public List<String> outOfStock() {
        return products.findAll().stream()
                .filter(p -> p.getStockQuantity() == 0).map(Product::getName).toList();
    }

    public FinancialStatsDto financial() {
        List<Invoice> all = invoices.findAll();
        BigDecimal revenue = sum(all, this::total);
        BigDecimal outstanding = sum(all, this::remaining);
        List<ClientSummaryDto> debts = summaries().stream()
                .filter(s -> s.debt().signum() > 0)
                .sorted(Comparator.comparing(ClientSummaryDto::debt).reversed()).toList();
        return new FinancialStatsDto(revenue, revenue.subtract(outstanding), outstanding, debts);
    }

    private List<ClientSummaryDto> summaries() {
        return invoices.findAll().stream()
                .collect(Collectors.groupingBy(Invoice::getClient)).entrySet().stream()
                .map(e -> new ClientSummaryDto(e.getKey().getId(), e.getKey().getName(),
                        e.getValue().size(), sum(e.getValue(), this::total),
                        sum(e.getValue(), this::remaining)))
                .toList();
    }

    private List<ProductSalesDto> sales(List<Invoice> list) {
        return list.stream().flatMap(i -> i.getLines().stream())
                .collect(Collectors.groupingBy(InvoiceLine::getProduct,
                        Collectors.summingInt(InvoiceLine::getQuantity)))
                .entrySet().stream()
                .sorted(Map.Entry.<Product, Integer>comparingByValue().reversed())
                .map(e -> new ProductSalesDto(e.getKey().getName(), e.getValue())).toList();
    }

    private BigDecimal linesTotal(Invoice i) {
        return i.getLines().stream()
                .map(l -> l.getUnitPrice().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal total(Invoice i) {           // in TND
        return linesTotal(i).multiply(i.getExchangeRate()).setScale(3, RoundingMode.HALF_UP);
    }

    private BigDecimal remaining(Invoice i) {       // in TND
        BigDecimal paid = i.getPayments().stream()
                .map(p -> p.getAmount().multiply(p.getExchangeRate()))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(i.getExchangeRate(), 3, RoundingMode.HALF_UP);
        return linesTotal(i).subtract(paid).max(BigDecimal.ZERO)
                .multiply(i.getExchangeRate()).setScale(3, RoundingMode.HALF_UP);
    }

    private BigDecimal sum(List<Invoice> list, Function<Invoice, BigDecimal> value) {
        return list.stream().map(value).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}