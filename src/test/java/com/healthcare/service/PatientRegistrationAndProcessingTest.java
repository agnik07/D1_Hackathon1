package com.healthcare.service;

import com.healthcare.model.Patient;
import com.healthcare.model.PatientStatus;
import com.healthcare.repository.InMemoryPatientRepository;
import com.healthcare.util.PatientDataGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for patient registration and processing.
 */
final class PatientRegistrationAndProcessingTest {

    @Test
    void registrationService_shouldRegisterAndCaptureVitals() {
        InMemoryPatientRepository patientRepository = new InMemoryPatientRepository();
        com.healthcare.repository.InMemoryVitalsRepository vitalsRepository =
                new com.healthcare.repository.InMemoryVitalsRepository();

        PatientRegistrationService service =
                new PatientRegistrationService(patientRepository, vitalsRepository);
        Patient registered = service.registerPatient("P-1", "John Doe");
        Patient updated = service.captureVitals(registered.patientId(), PatientDataGenerator.johnDoe().vitals());

        assertEquals("John Doe", updated.name());
        assertTrue(updated.vitals() != null);
    }

    @Test
    void processingEngine_shouldComputeDashboardStatsFor1000Patients() {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        PatientDataGenerator.generatePatientsWithVitals(1000).forEach(repository::save);

        PatientProcessingEngine engine = new PatientProcessingEngine(repository);

        assertEquals(1000, engine.totalPatients());
        assertTrue(engine.calculateAverageHeartRate() > 0);
        assertTrue(engine.countCriticalPatients() >= 0);
    }

    @Test
    void summaryService_shouldMarkJohnDoeAsStable() {
        PatientVitalsSummaryService summaryService = new PatientVitalsSummaryService();
        Patient john = PatientDataGenerator.johnDoe();

        assertEquals(PatientStatus.STABLE, summaryService.determineStatus(john.vitals()));
        assertTrue(summaryService.generateSummary(john).contains("John Doe"));
        assertTrue(summaryService.generateSummary(john).contains("Status: STABLE"));
    }

    @Test
    void analyticsService_imperativeAndDeclarativeShouldMatch() {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        PatientDataGenerator.generatePatientsWithVitals(500).forEach(repository::save);

        PatientAnalyticsService analytics = new PatientAnalyticsService(repository);
        assertEquals(
                analytics.getCriticalPatientsImperative().size(),
                analytics.getCriticalPatientsDeclarative().size()
        );
    }
}
