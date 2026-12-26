package tn.iit.sales.services;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.ClientDto;
import tn.iit.sales.metier.ClientMetier;

import java.util.List;

@Component
@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClientServiceImpl implements ClientService {
    private final ClientMetier metier;
    public ClientServiceImpl(ClientMetier metier) { this.metier = metier; }

    public List<ClientDto> findAll() { return metier.findAll(); }
    public ClientDto findById(Long id) { return metier.findById(id); }
    public Response create(ClientDto dto) {
        return Response.status(201).entity(metier.create(dto)).build();
    }
    public ClientDto update(Long id, ClientDto dto) { return metier.update(id, dto); }
    public void delete(Long id) { metier.delete(id); }
}