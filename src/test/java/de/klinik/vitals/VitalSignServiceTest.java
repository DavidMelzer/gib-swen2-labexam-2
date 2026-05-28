package de.klinik.vitals;

import de.klinik.vitals.domain.Patient;
import de.klinik.vitals.dto.VitalSignDTO;
import de.klinik.vitals.domain.VitalType;
import de.klinik.vitals.service.VitalSignService;
import de.klinik.vitals.repository.PatientRepository;
import de.klinik.vitals.repository.VitalSignRepository;
import de.klinik.vitals.service.AlertService;
import de.klinik.vitals.exception.PatientNotFoundException;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import de.klinik.vitals.domain.VitalSign;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class VitalSignServiceTest {

    @Inject
    VitalSignService vitalSignService;

    @InjectMock
    PatientRepository patientRepository;

    @InjectMock
    VitalSignRepository vitalSignRepository;

    @InjectMock
    AlertService alertService;

    @Test
    public void testRecordVitalSign() {
        Long patientId = 1L;
        Patient patient = new Patient();
        patient.id = patientId;
        patient.name = "Test Patient";

        when(patientRepository.findByIdOptional(patientId)).thenReturn(Optional.of(patient));

        VitalSignDTO dto = new VitalSignDTO();
        dto.type = VitalType.HR;
        dto.value = 75.0;
        dto.unit = "bpm";

        vitalSignService.recordVitalSign(patientId, dto);

        verify(vitalSignRepository, times(1)).persist(any(VitalSign.class));
    }

    @Test
    public void testRecordVitalSignInvalidPatient() {
        Long patientId = 999L;
        when(patientRepository.findByIdOptional(patientId)).thenReturn(Optional.empty());

        VitalSignDTO dto = new VitalSignDTO();
        dto.type = VitalType.HR;
        dto.value = 75.0;

        assertThrows(PatientNotFoundException.class, () -> {
            vitalSignService.recordVitalSign(patientId, dto);
        });
    }
}
