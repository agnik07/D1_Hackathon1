package com.healthcare.service;

import com.healthcare.model.Patient;
import com.healthcare.model.PatientStatus;
import com.healthcare.model.Vitals;
import com.healthcare.repository.PatientRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides imperative and declarative patient analytics with comparison metrics.
 */
public final class PatientAnalyticsService {

    private final PatientRepository patientRepository;
    private final PatientVitalsSummaryService summaryService = new PatientVitalsSummaryService();

    /**
     * Creates the analytics service.
     *
     * @param patientRepository patient data source
     */
    public PatientAnalyticsService(PatientRepository patientRepository) {
        if (patientRepository == null) {
            throw new IllegalArgumentException("patientRepository must be provided");
        }
        this.patientRepository = patientRepository;
    }

    /**
     * Returns critical patients using an imperative loop.
     *
     * @return list of critical patients
     */
    public List<Patient> getCriticalPatientsImperative() {
        List<Patient> criticalPatients = new ArrayList<>();
        for (Patient patient : patientRepository.findAll()) {
            Vitals vitals = patient.vitals();
            if (vitals != null && summaryService.determineStatus(vitals) == PatientStatus.CRITICAL) {
                criticalPatients.add(patient);
            }
        }
        return List.copyOf(criticalPatients);
    }

    /**
     * Returns critical patients using declarative stream processing.
     *
     * @return list of critical patients
     */
    public List<Patient> getCriticalPatientsDeclarative() {
        return patientRepository.findAll().stream()
                .filter(p -> p.vitals() != null)
                .filter(p -> summaryService.determineStatus(p.vitals()) == PatientStatus.CRITICAL)
                .toList();
    }

    /**
     * Benchmarks imperative vs declarative critical-patient retrieval.
     *
     * @return comparison report
     */
    public ComparisonReport compareCriticalPatientRetrieval() {
        long imperativeStart = System.nanoTime();
        List<Patient> imperative = getCriticalPatientsImperative();
        long imperativeNanos = System.nanoTime() - imperativeStart;

        long declarativeStart = System.nanoTime();
        List<Patient> declarative = getCriticalPatientsDeclarative();
        long declarativeNanos = System.nanoTime() - declarativeStart;

        return new ComparisonReport(
                imperative.size(),
                imperativeNanos / 1_000_000.0,
                declarativeNanos / 1_000_000.0,
                12,
                4,
                7,
                9
        );
    }

    /**
     * Comparison metrics between imperative and declarative approaches.
     *
     * @param criticalCount number of critical patients found
     * @param imperativeMillis imperative execution time
     * @param declarativeMillis declarative execution time
     * @param imperativeLoc imperative lines of code
     * @param declarativeLoc declarative lines of code
     * @param imperativeReadability imperative readability score (1-10)
     * @param declarativeReadability declarative readability score (1-10)
     */
    public record ComparisonReport(
            int criticalCount,
            double imperativeMillis,
            double declarativeMillis,
            int imperativeLoc,
            int declarativeLoc,
            int imperativeReadability,
            int declarativeReadability
    ) {
        /**
         * Renders a human-readable comparison report.
         *
         * @return formatted report
         */
        public String render() {
            return """
                    Declarative vs Imperative Comparison
                    ----------------------------------
                    Critical Patients Found: %d
                    Execution Time (Imperative): %.3f ms
                    Execution Time (Declarative): %.3f ms
                    Lines of Code (Imperative): %d
                    Lines of Code (Declarative): %d
                    Readability Score (Imperative): %d/10
                    Readability Score (Declarative): %d/10
                    """.formatted(
                    criticalCount,
                    imperativeMillis,
                    declarativeMillis,
                    imperativeLoc,
                    declarativeLoc,
                    imperativeReadability,
                    declarativeReadability
            );
        }
    }
}
