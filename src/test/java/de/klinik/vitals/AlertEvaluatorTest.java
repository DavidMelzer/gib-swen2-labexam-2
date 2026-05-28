package de.klinik.vitals;

import de.klinik.vitals.domain.*;
import de.klinik.vitals.service.AlertEvaluator;
import de.klinik.vitals.repository.AlertThresholdRepository;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@QuarkusTest
public class AlertEvaluatorTest {

    @Inject
    AlertEvaluator alertEvaluator;

    @InjectMock
    AlertThresholdRepository alertThresholdRepository;

    @Test
    public void testEvaluateNormalValue() {
        AlertThreshold threshold = new AlertThreshold();
        threshold.vitalType = VitalType.HR;
        threshold.minValue = 60.0;
        threshold.maxValue = 100.0;

        when(alertThresholdRepository.findByType(VitalType.HR)).thenReturn(Optional.of(threshold));

        VitalSign vs = new VitalSign();
        vs.type = VitalType.HR;
        vs.value = 75.0;

        Optional<Alert> alert = alertEvaluator.evaluate(vs);
        assertFalse(alert.isPresent());
    }

    @Test
    public void testEvaluateCriticalHigh() {
        AlertThreshold threshold = new AlertThreshold();
        threshold.vitalType = VitalType.HR;
        threshold.minValue = 60.0;
        threshold.maxValue = 100.0;

        when(alertThresholdRepository.findByType(VitalType.HR)).thenReturn(Optional.of(threshold));

        VitalSign vs = new VitalSign();
        vs.type = VitalType.HR;
        vs.value = 150.0; // Very high

        Optional<Alert> alert = alertEvaluator.evaluate(vs);
        assertTrue(alert.isPresent());
        assertEquals(Severity.CRITICAL, alert.get().severity);
    }

    @Test
    public void testEvaluateWarningLow() {
        AlertThreshold threshold = new AlertThreshold();
        threshold.vitalType = VitalType.HR;
        threshold.minValue = 60.0;
        threshold.maxValue = 100.0;

        when(alertThresholdRepository.findByType(VitalType.HR)).thenReturn(Optional.of(threshold));

        VitalSign vs = new VitalSign();
        vs.type = VitalType.HR;
        vs.value = 55.0; // Just below 60

        Optional<Alert> alert = alertEvaluator.evaluate(vs);
        assertTrue(alert.isPresent());
        assertEquals(Severity.WARNING, alert.get().severity);
    }
}
