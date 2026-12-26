package tn.iit.sales.dto;

import java.math.BigDecimal;

public record LineDto(String productName, int quantity, BigDecimal unitPrice) {}