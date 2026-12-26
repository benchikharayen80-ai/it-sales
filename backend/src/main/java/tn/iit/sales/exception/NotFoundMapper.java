package tn.iit.sales.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NotFoundMapper implements ExceptionMapper<ResourceNotFoundException> {
    public Response toResponse(ResourceNotFoundException e) {
        return Response.status(404).type(MediaType.APPLICATION_JSON)
                .entity(new ErrorResponse(404, e.getMessage())).build();
    }
}