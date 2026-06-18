package com.healthcare.repository;

import com.healthcare.model.Vitals;

/**
 * Extended repository supporting vitals persistence.
 */
public interface MutableVitalsRepository extends VitalsRepository {

    /**
     * Stores the latest vitals snapshot for a patient.
     *
     * @param patientId patient identifier
     * @param vitals vitals snapshot
     */
    void saveVitals(String patientId, Vitals vitals);
}
