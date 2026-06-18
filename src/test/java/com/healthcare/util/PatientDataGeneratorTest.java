package com.healthcare.util;

import com.healthcare.model.Patient;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for patient data generation.
 */
final class PatientDataGeneratorTest {

    @Test
    void generatePatientsWithVitals_shouldCreateRequestedCount() {
        List<Patient> patients = PatientDataGenerator.generatePatientsWithVitals(1000);
        assertEquals(1000, patients.size());
    }

    @Test
    void johnDoe_shouldHaveStableVitals() {
        Patient john = PatientDataGenerator.johnDoe();
        assertEquals("John Doe", john.name());
        assertEquals(82, john.vitals().heartRateBpm());
    }
}
