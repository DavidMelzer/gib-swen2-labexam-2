package de.klinik.vitals.repository;

import de.klinik.vitals.domain.AlertThreshold;
import de.klinik.vitals.domain.VitalType;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

@ApplicationScoped
public class AlertThresholdRepository implements PanacheRepository<AlertThreshold> {
    public Optional<AlertThreshold> findByType(VitalType type) {
        return find("vitalType", type).firstResultOptional();
    }
}
