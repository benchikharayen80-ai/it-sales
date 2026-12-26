package tn.iit.sales.services;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.CurrencyDto;
import tn.iit.sales.metier.CurrencyMetier;

import java.util.List;

@Component
@Path("/currencies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CurrencyServiceImpl implements CurrencyService {
    private final CurrencyMetier metier;
    public CurrencyServiceImpl(CurrencyMetier metier) { this.metier = metier; }

    public List<CurrencyDto> findAll() { return metier.findAll(); }
    public Response create(CurrencyDto d) {
        return Response.status(201).entity(metier.create(d)).build();
    }
    public CurrencyDto update(Long id, CurrencyDto d) { return metier.update(id, d); }
    public void delete(Long id) { metier.delete(id); }
}