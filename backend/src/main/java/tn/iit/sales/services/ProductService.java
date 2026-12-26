package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.ProductDto;

import java.util.List;

public interface ProductService {
    @GET
    List<ProductDto> findAll();
    @POST
    Response create(@Valid ProductDto dto);
    @PUT
    @Path("/{id}") ProductDto update(@PathParam("id") Long id, @Valid ProductDto dto);
    @DELETE
    @Path("/{id}") void delete(@PathParam("id") Long id);
}
