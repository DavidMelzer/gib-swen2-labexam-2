package de.klinik.vitals.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Alert extends PanacheEntity {
    @ManyToOne
    public VitalSign vitalSign;

    @Enumerated(EnumType.STRING)
    public Severity severity;

    public String message;
    public boolean acknowledged;
    public LocalDateTime createdAt;
}
