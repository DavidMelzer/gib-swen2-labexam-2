package de.klinik.vitals.controller;

import de.klinik.vitals.domain.Alert;
import de.klinik.vitals.repository.AlertRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/patients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlertController {

    @Inject
    AlertRepository alertRepository;

    @GET
    @Path("/{patientId}/alerts")
    public List<Alert> getAlerts(@PathParam("patientId") Long patientId) {
        return alertRepository.find("vitalSign.patient.id", patientId).list();
    }
}
