package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.InvoiceDto;
import tn.iit.sales.dto.InvoiceRequest;

import java.util.List;

public interface InvoiceService {
    @GET
    List<InvoiceDto> findAll();
    @POST
    Response create(@Valid InvoiceRequest request);
    @DELETE
    @Path("/{id}") void delete(@PathParam("id") Long id);
}