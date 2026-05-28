package de.klinik.vitals.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
public class AlertThreshold extends PanacheEntity {
    @Enumerated(EnumType.STRING)
    public VitalType vitalType;
    public Double minValue;
    public Double maxValue;
    public String unit;
}
