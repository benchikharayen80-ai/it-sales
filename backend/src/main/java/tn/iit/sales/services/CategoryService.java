package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    @GET
    List<CategoryDto> findAll();
    @POST
    Response create(@Valid CategoryDto dto);
    @PUT
    @Path("/{id}") CategoryDto update(@PathParam("id") Long id, @Valid CategoryDto dto);
    @DELETE
    @Path("/{id}") void delete(@PathParam("id") Long id);
}