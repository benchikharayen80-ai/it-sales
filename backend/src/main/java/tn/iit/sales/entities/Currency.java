package tn.iit.sales.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String code;          // TND, EUR, USD
    private BigDecimal rateToBase; // value of 1 unit in TND

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setRateToBase(BigDecimal rateToBase) {
        this.rateToBase = rateToBase;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public BigDecimal getRateToBase() {
        return rateToBase;
    }

    public Currency() {
    }

    public Currency(String code, BigDecimal rateToBase) {
        this.code = code;
        this.rateToBase = rateToBase;
    }
}