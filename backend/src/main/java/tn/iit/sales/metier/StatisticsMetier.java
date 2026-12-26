package tn.iit.sales.metier;

import tn.iit.sales.dto.ClientStatsDto;
import tn.iit.sales.dto.ClientSummaryDto;
import tn.iit.sales.dto.FinancialStatsDto;
import tn.iit.sales.dto.ProductSalesDto;

import java.util.List;

public interface StatisticsMetier {
    ClientStatsDto clientStats(Long clientId);
    List<ClientSummaryDto> loyalClients();
    List<ProductSalesDto> bestProducts(Integer year);
    List<String> outOfStock();
    FinancialStatsDto financial();
}