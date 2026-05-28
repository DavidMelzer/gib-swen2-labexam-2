package de.klinik.vitals.repository;

import de.klinik.vitals.domain.VitalSign;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class VitalSignRepository implements PanacheRepository<VitalSign> {
    public List<VitalSign> findByPatientId(Long patientId) {
        return find("patient.id = ?1 order by timestamp desc", patientId).list();
    }
}
