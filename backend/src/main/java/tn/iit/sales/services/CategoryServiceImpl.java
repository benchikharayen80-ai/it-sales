package tn.iit.sales.services;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;
import tn.iit.sales.dto.CategoryDto;
import tn.iit.sales.metier.CategoryMetier;

import java.util.List;

@Component
@Path("/categories")
@Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMetier metier;
    public CategoryServiceImpl(CategoryMetier metier) { this.metier = metier; }
    public List<CategoryDto> findAll() { return metier.findAll(); }
    public Response create(CategoryDto d) { return Response.status(201).entity(metier.create(d)).build(); }
    public CategoryDto update(Long id, CategoryDto d) { return metier.update(id, d); }
    public void delete(Long id) { metier.delete(id); }
}