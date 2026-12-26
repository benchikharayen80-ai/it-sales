package tn.iit.sales.services;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.InvoiceDto;
import tn.iit.sales.dto.InvoiceRequest;
import tn.iit.sales.metier.InvoiceMetier;

import java.util.List;

@Component
@Path("/invoices")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceMetier metier;
    public InvoiceServiceImpl(InvoiceMetier metier) { this.metier = metier; }

    public List<InvoiceDto> findAll() { return metier.findAll(); }
    public Response create(InvoiceRequest r) {
        return Response.status(201).entity(metier.create(r)).build();
    }
    public void delete(Long id) { metier.delete(id); }
}