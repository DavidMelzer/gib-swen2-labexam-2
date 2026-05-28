package de.klinik.vitals.dto;

import de.klinik.vitals.domain.VitalType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class VitalSignDTO {
    public Long id;
    
    @NotNull
    public VitalType type;
    
    @NotNull
    public Double value;
    
    public String unit;
    public LocalDateTime timestamp;
    public Long patientId;
}
