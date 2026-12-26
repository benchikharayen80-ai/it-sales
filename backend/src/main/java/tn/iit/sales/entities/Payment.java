package tn.iit.sales.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public Currency getCurrency() {
        return currency;
    }

    public Payment(LocalDate date, BigDecimal amount, BigDecimal exchangeRate, PaymentMethod method, Invoice invoice, Currency currency) {
        this.date = date;
        this.amount = amount;
        this.exchangeRate = exchangeRate;
        this.method = method;
        this.invoice = invoice;
        this.currency = currency;
    }

    public Payment() {
    }

    private LocalDate date;
    private BigDecimal amount;
    private BigDecimal exchangeRate;
    @Enumerated(EnumType.STRING)
    private PaymentMethod method;
    @ManyToOne(optional = false)
    private Invoice invoice;
    @ManyToOne(optional = false)
    private Currency currency;
}