package tn.iit.sales.dto;

import java.math.BigDecimal;

public record PaymentDto(Long id, String date, String invoiceNumber, String clientName,
                         BigDecimal amount, String currencyCode, String method) {}