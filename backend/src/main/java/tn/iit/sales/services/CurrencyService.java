package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.CurrencyDto;

import java.util.List;

public interface CurrencyService {
    @GET
    List<CurrencyDto> findAll();
    @POST
    Response create(@Valid CurrencyDto dto);
    @PUT
    @Path("/{id}") CurrencyDto update(@PathParam("id") Long id, @Valid CurrencyDto dto);
    @DELETE @Path("/{id}") void delete(@PathParam("id") Long id);
}
