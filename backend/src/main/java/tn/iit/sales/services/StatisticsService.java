package tn.iit.sales.services;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import tn.iit.sales.dto.ClientStatsDto;
import tn.iit.sales.dto.ClientSummaryDto;
import tn.iit.sales.dto.FinancialStatsDto;
import tn.iit.sales.dto.ProductSalesDto;

import java.util.List;

public interface StatisticsService {
    @GET
    @Path("/clients/{id}")
    ClientStatsDto clientStats(@PathParam("id") Long id);
    @GET @Path("/loyal-clients")
    List<ClientSummaryDto> loyalClients();
    @GET @Path("/best-products") List<ProductSalesDto> bestProducts(@QueryParam("year") Integer year);
    @GET @Path("/out-of-stock") List<String> outOfStock();
    @GET @Path("/financial")
    FinancialStatsDto financial();
}