package de.klinik.vitals.service;

import de.klinik.vitals.domain.*;
import de.klinik.vitals.dto.VitalSignDTO;
import de.klinik.vitals.repository.PatientRepository;
import de.klinik.vitals.repository.VitalSignRepository;
import de.klinik.vitals.exception.PatientNotFoundException;
import de.klinik.vitals.validator.VitalSignValidator;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class VitalSignService {

    @Inject
    PatientRepository patientRepository;

    @Inject
    VitalSignRepository vitalSignRepository;

    @Inject
    AlertService alertService;

    @Inject
    AlertEvaluator alertEvaluator;

    @Inject
    VitalSignValidator validator;

    @Transactional
    public void recordVitalSign(Long patientId, VitalSignDTO dto) {
        validator.validate(dto);
        
        Patient patient = patientRepository.findByIdOptional(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found: " + patientId));
        
        VitalSign entity = new VitalSign();
        entity.patient = patient;
        entity.type = dto.type;
        entity.value = dto.value;
        entity.unit = dto.unit;
        entity.timestamp = LocalDateTime.now();
        
        vitalSignRepository.persist(entity);

        alertEvaluator.evaluate(entity).ifPresent(alert -> {
            alertService.createAlert(entity, alert.severity, alert.message);
        });
    }

    public List<VitalSignDTO> getPatientVitals(Long patientId) {
        return vitalSignRepository.findByPatientId(patientId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private VitalSignDTO mapToDTO(VitalSign entity) {
        VitalSignDTO dto = new VitalSignDTO();
        dto.id = entity.id;
        dto.type = entity.type;
        dto.value = entity.value;
        dto.unit = entity.unit;
        dto.timestamp = entity.timestamp;
        dto.patientId = entity.patient.id;
        return dto;
    }
}
