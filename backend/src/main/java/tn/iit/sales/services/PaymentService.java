package tn.iit.sales.services;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.iit.sales.dto.PaymentDto;
import tn.iit.sales.dto.PaymentRequest;

import java.util.List;

public interface PaymentService {
    @GET
    List<PaymentDto> findAll();
    @POST
    Response create(@Valid PaymentRequest request);
    @DELETE
    @Path("/{id}") void delete(@PathParam("id") Long id);
}