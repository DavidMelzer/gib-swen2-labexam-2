package de.klinik.vitals.controller;

import de.klinik.vitals.dto.VitalSignDTO;
import de.klinik.vitals.service.VitalSignService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/patients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VitalSignController {

    @Inject
    VitalSignService vitalSignService;

    @POST
    @Path("/{patientId}/vitals")
    public Response recordVital(@PathParam("patientId") Long patientId, VitalSignDTO dto) {
        vitalSignService.recordVitalSign(patientId, dto);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    @Path("/{patientId}/vitals")
    public List<VitalSignDTO> getVitals(@PathParam("patientId") Long patientId) {
        return vitalSignService.getPatientVitals(patientId);
    }
}
