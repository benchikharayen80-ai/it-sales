package tn.iit.sales.services;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.ProductDto;
import tn.iit.sales.metier.ProductMetier;

import java.util.List;

@Component
@Path("/products")
@Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class ProductServiceImpl implements ProductService {
    private final ProductMetier metier;
    public ProductServiceImpl(ProductMetier metier) { this.metier = metier; }
    public List<ProductDto> findAll() { return metier.findAll(); }
    public Response create(ProductDto d) { return Response.status(201).entity(metier.create(d)).build(); }
    public ProductDto update(Long id, ProductDto d) { return metier.update(id, d); }
    public void delete(Long id) { metier.delete(id); }
}