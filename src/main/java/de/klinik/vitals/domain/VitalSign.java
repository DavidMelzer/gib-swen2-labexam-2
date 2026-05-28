package de.klinik.vitals.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class VitalSign extends PanacheEntity {
    @ManyToOne
    public Patient patient;

    @Enumerated(EnumType.STRING)
    public VitalType type;

    @Column(name = "measured_value")
    public Double value;
    public String unit;
    public LocalDateTime timestamp;
}
