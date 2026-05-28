package de.klinik.vitals.service;

import de.klinik.vitals.domain.Alert;
import de.klinik.vitals.domain.AlertThreshold;
import de.klinik.vitals.domain.Severity;
import de.klinik.vitals.domain.VitalSign;
import de.klinik.vitals.repository.AlertThresholdRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Optional;

@ApplicationScoped
public class AlertEvaluator {

    @Inject
    AlertThresholdRepository thresholdRepository;

    public Optional<Alert> evaluate(VitalSign vitalSign) {
        return thresholdRepository.findByType(vitalSign.type).flatMap(threshold -> {
            if (vitalSign.value < threshold.minValue || vitalSign.value > threshold.maxValue) {
                Alert alert = new Alert();
                alert.vitalSign = vitalSign;
                alert.severity = (vitalSign.value < threshold.minValue * 0.8 || vitalSign.value > threshold.maxValue * 1.2) 
                                 ? Severity.CRITICAL : Severity.WARNING;
                alert.message = String.format("%s value %.1f is outside threshold [%.1f - %.1f]", 
                                vitalSign.type, vitalSign.value, threshold.minValue, threshold.maxValue);
                return Optional.of(alert);
            }
            return Optional.empty();
        });
    }
}
