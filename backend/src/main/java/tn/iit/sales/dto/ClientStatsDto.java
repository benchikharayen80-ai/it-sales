package tn.iit.sales.dto;

import java.math.BigDecimal;
import java.util.List;

public record ClientStatsDto(BigDecimal revenue, BigDecimal outstanding,
                             long paidInvoices, long unpaidInvoices, List<ProductSalesDto> topProducts) {}