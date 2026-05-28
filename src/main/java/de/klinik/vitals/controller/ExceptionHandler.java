package de.klinik.vitals.controller;

import de.klinik.vitals.exception.InvalidVitalSignException;
import de.klinik.vitals.exception.PatientNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ExceptionHandler implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {
        if (exception instanceof PatientNotFoundException) {
            return Response.status(Response.Status.NOT_FOUND).entity(exception.getMessage()).build();
        }
        if (exception instanceof InvalidVitalSignException) {
            return Response.status(Response.Status.BAD_REQUEST).entity(exception.getMessage()).build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Internal Server Error: " + exception.getMessage())
                .build();
    }
}
