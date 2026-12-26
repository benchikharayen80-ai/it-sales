package tn.iit.sales.services;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.PaymentDto;
import tn.iit.sales.dto.PaymentRequest;
import tn.iit.sales.metier.PaymentMetier;

import java.util.List;

@Component
@Path("/payments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentServiceImpl implements PaymentService {
    private final PaymentMetier metier;
    public PaymentServiceImpl(PaymentMetier metier) { this.metier = metier; }

    public List<PaymentDto> findAll() { return metier.findAll(); }
    public Response create(PaymentRequest r) {
        return Response.status(201).entity(metier.create(r)).build();
    }
    public void delete(Long id) { metier.delete(id); }
}