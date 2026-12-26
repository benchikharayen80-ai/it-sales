package tn.iit.sales.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String number;
    private LocalDate date;
    private BigDecimal exchangeRate;


    public void setId(Long id) {
        this.id = id;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setLines(List<InvoiceLine> lines) {
        this.lines = lines;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public Client getClient() {
        return client;
    }

    public Currency getCurrency() {
        return currency;
    }

    public List<InvoiceLine> getLines() {
        return lines;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    @ManyToOne(optional = false)
    private Client client;
    @ManyToOne(optional = false)
    private Currency currency;
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceLine> lines = new ArrayList<>();
    @OneToMany(mappedBy = "invoice")
    private List<Payment> payments = new ArrayList<>();

    public Invoice(String number, LocalDate date, BigDecimal exchangeRate,
                   Client client, Currency currency) {
        this.number = number;
        this.date = date;
        this.exchangeRate = exchangeRate;
        this.client = client;
        this.currency = currency;
    }

    public Invoice() {
    }
}