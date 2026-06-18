package com.healthcare.service;

import com.healthcare.model.Patient;
import com.healthcare.model.PatientStatus;
import com.healthcare.model.Vitals;
import com.healthcare.repository.PatientRepository;

import java.util.Collection;

/**
 * Iterative engine for processing multiple patients and computing dashboard statistics.
 */
public final class PatientProcessingEngine {

    private final PatientRepository patientRepository;
    private final PatientVitalsSummaryService summaryService = new PatientVitalsSummaryService();

    /**
     * Creates the processing engine.
     *
     * @param patientRepository patient data source
     */
    public PatientProcessingEngine(PatientRepository patientRepository) {
        if (patientRepository == null) {
            throw new IllegalArgumentException("patientRepository must be provided");
        }
        this.patientRepository = patientRepository;
    }

    /**
     * Calculates the average heart rate across all patients with vitals.
     *
     * @return average heart rate in bpm
     */
    public double calculateAverageHeartRate() {
        Collection<Patient> patients = patientRepository.findAll();
        double sum = 0.0;
        long count = 0L;
        for (Patient patient : patients) {
            Vitals vitals = patient.vitals();
            if (vitals != null) {
                sum += vitals.heartRateBpm();
                count++;
            }
        }
        return count == 0L ? 0.0 : sum / count;
    }

    /**
     * Calculates the average temperature across all patients with vitals.
     *
     * @return average temperature in Celsius
     */
    public double calculateAverageTemperature() {
        Collection<Patient> patients = patientRepository.findAll();
        double sum = 0.0;
        long count = 0L;
        for (Patient patient : patients) {
            Vitals vitals = patient.vitals();
            if (vitals != null) {
                sum += vitals.temperatureC();
                count++;
            }
        }
        return count == 0L ? 0.0 : sum / count;
    }

    /**
     * Counts patients in critical status.
     *
     * @return number of critical patients
     */
    public long countCriticalPatients() {
        long criticalCount = 0L;
        for (Patient patient : patientRepository.findAll()) {
            Vitals vitals = patient.vitals();
            if (vitals != null && summaryService.determineStatus(vitals) == PatientStatus.CRITICAL) {
                criticalCount++;
            }
        }
        return criticalCount;
    }

    /**
     * Counts patients by status for dashboard rendering.
     *
     * @param status target status
     * @return count of patients in the given status
     */
    public long countPatientsByStatus(PatientStatus status) {
        long count = 0L;
        for (Patient patient : patientRepository.findAll()) {
            Vitals vitals = patient.vitals();
            if (vitals != null && summaryService.determineStatus(vitals) == status) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns total registered patients.
     *
     * @return patient count
     */
    public long totalPatients() {
        return patientRepository.findAll().size();
    }
}
