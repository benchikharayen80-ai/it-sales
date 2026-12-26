package tn.iit.sales.dto;

import java.math.BigDecimal;
import java.util.List;

public record InvoiceDto(Long id, String number, String date, Long clientId,
                         String clientName, String currencyCode, BigDecimal total, BigDecimal paid,
                         BigDecimal remaining, String status, List<LineDto> lines) {}