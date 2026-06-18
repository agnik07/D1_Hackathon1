package com.healthcare.util;

import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;

/**
 * Validation utilities for patient monitoring workflows.
 */
public final class ValidationUtil {

    private ValidationUtil() {
    }

    /**
     * Validates patient registration input.
     *
     * @param patientId patient identifier
     * @param name patient name
     * @throws IllegalArgumentException if invalid
     */
    public static void validatePatientRegistration(String patientId, String name) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be provided");
        }
    }

    /**
     * Validates that a vitals snapshot is usable by the engine.
     *
     * @param vitals snapshot to validate
     * @throws IllegalArgumentException if invalid
     */
    public static void validateVitalsForDecision(Vitals vitals) {
        if (vitals == null) {
            throw new IllegalArgumentException("vitals must be provided");
        }
        if (vitals.timestamp() == null) {
            throw new IllegalArgumentException("vitals.timestamp must be provided");
        }
    }

    /**
     * Validates that a patient has vitals before summary generation.
     *
     * @param patient patient to validate
     * @throws IllegalArgumentException if vitals are missing
     */
    public static void validatePatientHasVitals(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("patient must be provided");
        }
        if (patient.vitals() == null) {
            throw new IllegalArgumentException("patient must have vitals captured");
        }
        validateVitalsForDecision(patient.vitals());
    }
}
