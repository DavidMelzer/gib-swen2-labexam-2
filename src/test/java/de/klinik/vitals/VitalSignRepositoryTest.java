package de.klinik.vitals;

import de.klinik.vitals.domain.VitalSign;
import de.klinik.vitals.domain.VitalType;
import de.klinik.vitals.repository.VitalSignRepository;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class VitalSignRepositoryTest {

    @Inject
    VitalSignRepository vitalSignRepository;

    @Test
    public void testFindByPatientId() {
        List<VitalSign> vitals = vitalSignRepository.findByPatientId(1L);
        assertNotNull(vitals);
        // Seed data in schema.sql should have some vitals for patient 1
        assertFalse(vitals.isEmpty());
    }
}
