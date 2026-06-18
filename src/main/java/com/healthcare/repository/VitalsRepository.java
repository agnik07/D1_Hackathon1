package com.healthcare.repository;

import com.healthcare.model.Vitals;

/**
 * Repository for retrieving vitals snapshots.
 */
public interface VitalsRepository {

    /**
     * Retrieves the latest vitals snapshot for a patient.
     *
     * @param patientId patient identifier
     * @return latest vitals snapshot
     */
    Vitals getLatestVitals(String patientId);
}

