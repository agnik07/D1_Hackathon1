package com.healthcare.repository;

import com.healthcare.model.Vitals;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Edge-case tests for vitals repository.
 */
final class VitalsRepositoryEdgeCaseTest {

    @Test
    void getLatestVitals_shouldRejectUnknownPatient() {
        InMemoryVitalsRepository repository = new InMemoryVitalsRepository();
        assertThrows(IllegalArgumentException.class, () -> repository.getLatestVitals("UNKNOWN"));
    }

    @Test
    void saveVitals_shouldRejectNullVitals() {
        InMemoryVitalsRepository repository = new InMemoryVitalsRepository();
        assertThrows(IllegalArgumentException.class, () -> repository.saveVitals("P-1", null));
    }

    @Test
    void patientRepository_findByIdShouldRejectBlankId() {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        assertThrows(IllegalArgumentException.class, () -> repository.findById(" "));
    }

    @Test
    void vitalsRecord_shouldRejectOutOfRangeTemperature() {
        assertThrows(IllegalArgumentException.class, () ->
                new Vitals(Instant.now(), 80, 98, 120, 80, 16, 50.0));
    }
}
