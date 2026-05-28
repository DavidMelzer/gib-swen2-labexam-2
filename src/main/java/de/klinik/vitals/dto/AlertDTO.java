package de.klinik.vitals.dto;

import de.klinik.vitals.domain.Severity;
import java.time.LocalDateTime;

public class AlertDTO {
    public Long id;
    public Long vitalSignId;
    public Severity severity;
    public String message;
    public boolean acknowledged;
    public LocalDateTime createdAt;
}
