package de.klinik.vitals.validator;

import de.klinik.vitals.dto.VitalSignDTO;
import de.klinik.vitals.exception.InvalidVitalSignException;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VitalSignValidator {

    public void validate(VitalSignDTO dto) {
        if (dto.value == null) {
            throw new InvalidVitalSignException("Value cannot be null");
        }
        
        switch (dto.type) {
            case HR:
                if (dto.value < 0 || dto.value > 300) throw new InvalidVitalSignException("Invalid Heart Rate");
                break;
            case BP:
                if (dto.value < 0 || dto.value > 400) throw new InvalidVitalSignException("Invalid Blood Pressure");
                break;
            case O2SAT:
                if (dto.value < 0 || dto.value > 100) throw new InvalidVitalSignException("Invalid O2 Saturation");
                break;
            case TEMP:
                if (dto.value < 20 || dto.value > 50) throw new InvalidVitalSignException("Invalid Temperature");
                break;
        }
    }
}
