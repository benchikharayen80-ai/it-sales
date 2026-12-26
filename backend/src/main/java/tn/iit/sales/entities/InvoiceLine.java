package tn.iit.sales.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class InvoiceLine {
    public void setId(Long id) {
        this.id = id;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public Product getProduct() {
        return product;
    }

    public InvoiceLine() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantity;
    private BigDecimal unitPrice;  // in the invoice currency
    @ManyToOne(optional = false)
    private Invoice invoice;
    @ManyToOne(optional = false)
    private Product product;

    public InvoiceLine(int quantity, BigDecimal unitPrice, Invoice invoice, Product product) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.invoice = invoice;
        this.product = product;
    }
}