package com.healthcare.repository;

import com.healthcare.model.Vitals;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Thread-safe in-memory repository for vitals with write support.
 */
public final class InMemoryVitalsRepository implements MutableVitalsRepository {

    private final ConcurrentHashMap<String, Vitals> latestVitalsByPatientId = new ConcurrentHashMap<>();

    /**
     * Creates a new in-memory repository.
     *
     * @param latestVitalsByPatientId map from patientId to vitals
     */
    public InMemoryVitalsRepository(Map<String, Vitals> latestVitalsByPatientId) {
        if (latestVitalsByPatientId != null) {
            this.latestVitalsByPatientId.putAll(latestVitalsByPatientId);
        }
    }

    /**
     * Creates an empty repository.
     */
    public InMemoryVitalsRepository() {
    }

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

    @Override
    public void saveVitals(String patientId, Vitals vitals) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        if (vitals == null) {
            throw new IllegalArgumentException("vitals must be provided");
        }
        latestVitalsByPatientId.put(patientId, vitals);
    }
}
