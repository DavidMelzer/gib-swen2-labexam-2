package de.klinik.vitals.dto;

import de.klinik.vitals.domain.VitalType;

public class AlertThresholdDTO {
    public Long id;
    public VitalType vitalType;
    public Double minValue;
    public Double maxValue;
    public String unit;
}
