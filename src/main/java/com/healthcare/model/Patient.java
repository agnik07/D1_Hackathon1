package com.healthcare.model;

/**
 * Represents a patient identity.
 *
 * <p>This class is immutable.
 */
public record Patient(String patientId, String name) {
    /**
     * Creates a new patient.
     *
     * @param patientId unique patient identifier
     * @param name display name
     */
    public Patient {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be provided");
        }
    }
}

