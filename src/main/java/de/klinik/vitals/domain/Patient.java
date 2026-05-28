package de.klinik.vitals.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Patient extends PanacheEntity {
    public String name;
}
