package tn.iit.sales.services;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.ClientStatsDto;
import tn.iit.sales.dto.ClientSummaryDto;
import tn.iit.sales.dto.FinancialStatsDto;
import tn.iit.sales.dto.ProductSalesDto;
import tn.iit.sales.metier.StatisticsMetier;

import java.util.List;

@Component
@Path("/stats")
@Produces(MediaType.APPLICATION_JSON)
public class StatisticsServiceImpl implements StatisticsService {
    private final StatisticsMetier metier;
    public StatisticsServiceImpl(StatisticsMetier metier) { this.metier = metier; }

    public ClientStatsDto clientStats(Long id) { return metier.clientStats(id); }
    public List<ClientSummaryDto> loyalClients() { return metier.loyalClients(); }
    public List<ProductSalesDto> bestProducts(Integer year) { return metier.bestProducts(year); }
    public List<String> outOfStock() { return metier.outOfStock(); }
    public FinancialStatsDto financial() { return metier.financial(); }
}