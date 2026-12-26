package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.ClientDto;

import java.util.List;

public interface ClientService {
    @GET
    List<ClientDto> findAll();
    @GET @Path("/{id}")
    ClientDto findById(@PathParam("id") Long id);
    @POST
    Response create(@Valid ClientDto dto);
    @PUT
    @Path("/{id}") ClientDto update(@PathParam("id") Long id, @Valid ClientDto dto);
    @DELETE @Path("/{id}") void delete(@PathParam("id") Long id);
}