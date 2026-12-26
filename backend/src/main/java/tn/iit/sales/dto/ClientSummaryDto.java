package tn.iit.sales.dto;

import java.math.BigDecimal;

public record ClientSummaryDto(Long clientId, String clientName, long invoiceCount,
                               BigDecimal revenue, BigDecimal debt) {}