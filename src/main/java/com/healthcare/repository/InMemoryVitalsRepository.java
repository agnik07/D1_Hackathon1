package com.healthcare.repository;

import com.healthcare.model.Vitals;

import java.util.Map;
import java.util.Objects;

/**
 * Thread-safe in-memory repository for vitals.
 *
 * <p>Intended for demos/testing; replace with persistence-backed implementation in production.
 */
public final class InMemoryVitalsRepository implements VitalsRepository {

    private final Map<String, Vitals> latestVitalsByPatientId;

    /**
     * Creates a new in-memory repository.
     *
     * @param latestVitalsByPatientId map from patientId to vitals
     */
    public InMemoryVitalsRepository(Map<String, Vitals> latestVitalsByPatientId) {
        if (latestVitalsByPatientId == null) {
            throw new IllegalArgumentException("latestVitalsByPatientId must be provided");
        }
        this.latestVitalsByPatientId = Map.copyOf(latestVitalsByPatientId);
    }

    /**
     * Retrieves the latest vitals snapshot for a patient.
     *
     * @param patientId patient identifier
     * @return latest vitals snapshot
     * @throws IllegalArgumentException if patientId is unknown
     */
    @Override
    public Vitals getLatestVitals(String patientId) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        Vitals vitals = latestVitalsByPatientId.get(patientId);
        if (vitals == null) {
            throw new IllegalArgumentException("No vitals found for patientId=" + patientId);
        }
        return Objects.requireNonNull(vitals);
    }
}

