package com.healthcare.visualization;

import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Patient;
import com.healthcare.repository.InMemoryPatientRepository;
import com.healthcare.service.PatientProcessingEngine;
import com.healthcare.util.PatientDataGenerator;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for console visualization components.
 */
final class VisualizationTest {

    @Test
    void alertFormatter_shouldFormatAlertWithRecommendations() {
        ClinicalAlert alert = new ClinicalAlert(
                "FEVER",
                ClinicalAlert.Severity.HIGH,
                "High temperature detected",
                Instant.now(),
                List.of(new ClinicalRecommendation("Infection screening advised."))
        );

        String formatted = AlertFormatter.formatAlert(alert);
        assertTrue(formatted.contains("FEVER"));
        assertTrue(formatted.contains("Infection screening advised."));
    }

    @Test
    void decisionRenderer_shouldRenderDecision() {
        Patient patient = PatientDataGenerator.johnDoe();
        ClinicalDecision decision = new ClinicalDecision(
                Instant.now(),
                List.of(),
                "No alerts detected."
        );

        DecisionConsoleRenderer renderer = new DecisionConsoleRenderer();
        String output = renderer.render(decision, patient);

        assertTrue(output.contains("John Doe"));
        assertTrue(output.contains("No alerts detected."));
    }

    @Test
    void monitoringDashboard_shouldRenderStatistics() {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        PatientDataGenerator.generatePatientsWithVitals(100).forEach(repository::save);

        MonitoringDashboard dashboard = new MonitoringDashboard(new PatientProcessingEngine(repository));
        String output = dashboard.render();

        assertTrue(output.contains("SMART PATIENT MONITORING"));
        assertTrue(output.contains("Total Patients: 100"));
        assertTrue(output.contains("Risk Distribution:"));
    }
}
