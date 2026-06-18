package com.healthcare.service;

import com.healthcare.engine.ClinicalDecisionEngine;
import com.healthcare.engine.rules.FeverRule;
import com.healthcare.engine.rules.HighHeartRateRule;
import com.healthcare.engine.rules.HypertensionRule;
import com.healthcare.engine.rules.LowHeartRateRule;
import com.healthcare.engine.rules.LowSpO2Rule;
import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;
import com.healthcare.repository.InMemoryVitalsRepository;
import com.healthcare.util.PatientDataGenerator;
import com.healthcare.util.TemperatureUtil;
import com.healthcare.util.ValidationUtil;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for clinical decision service and utilities.
 */
final class ClinicalDecisionServiceTest {

    @Test
    void decisionService_shouldProduceDecisionForPatient() {
        Patient patient = PatientDataGenerator.johnDoe();
        InMemoryVitalsRepository repository = new InMemoryVitalsRepository();
        repository.saveVitals(patient.patientId(), patient.vitals());

        ClinicalDecisionEngine engine = new ClinicalDecisionEngine(List.of(new HighHeartRateRule()));
        ClinicalDecisionService service = new ClinicalDecisionService(repository, engine);

        assertEquals(0, service.decide(patient.patientId()).alerts().size());
    }

    @Test
    void validationUtil_shouldRejectMissingPatientName() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validatePatientRegistration("P-1", ""));
    }

    @Test
    void temperatureUtil_shouldConvertCorrectly() {
        assertEquals(98.6, TemperatureUtil.toFahrenheit(37.0), 0.1);
        assertTrue(TemperatureUtil.formatFahrenheit(37.0).contains("°F"));
    }

    @Test
    void vitalsSummaryService_shouldDetectCriticalVitals() {
        PatientVitalsSummaryService service = new PatientVitalsSummaryService();
        Vitals critical = new Vitals(Instant.now(), 130, 88, 150, 95, 22, 39.5);
        Patient patient = new Patient("P-1", "Critical", critical, null, null);

        assertTrue(service.generateSummary(patient).contains("Status: CRITICAL"));
    }
}
