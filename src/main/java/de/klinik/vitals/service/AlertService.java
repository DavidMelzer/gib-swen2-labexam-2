package de.klinik.vitals.service;

import de.klinik.vitals.domain.Alert;
import de.klinik.vitals.domain.Severity;
import de.klinik.vitals.domain.VitalSign;
import de.klinik.vitals.repository.AlertRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

@ApplicationScoped
public class AlertService {

    @Inject
    AlertRepository alertRepository;

    @Transactional
    public void createAlert(VitalSign vitalSign, Severity severity, String message) {
        Alert alert = new Alert();
        alert.vitalSign = vitalSign;
        alert.severity = severity;
        alert.message = message;
        alert.acknowledged = false;
        alert.createdAt = LocalDateTime.now();
        alertRepository.persist(alert);
    }
}
