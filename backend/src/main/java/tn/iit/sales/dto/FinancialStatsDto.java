package tn.iit.sales.dto;

import java.math.BigDecimal;
import java.util.List;

public record FinancialStatsDto(BigDecimal revenue, BigDecimal collected,
                                BigDecimal outstanding, List<ClientSummaryDto> debts) {}