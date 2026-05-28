package de.klinik.vitals.repository;

import de.klinik.vitals.domain.Alert;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class AlertRepository implements PanacheRepository<Alert> {
    public List<Alert> findByPatientId(Long patientId) {
        return list("vitalSign.patient.id", patientId);
    }
}
