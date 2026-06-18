package com.healthcare.repository;

import com.healthcare.model.Patient;

import java.util.Collection;
import java.util.Optional;

/**
 * Repository for patient registration and retrieval.
 */
public interface PatientRepository {

    /**
     * Registers or replaces a patient record.
     *
     * @param patient patient to store
     */
    void save(Patient patient);

    /**
     * Retrieves a patient by identifier.
     *
     * @param patientId patient identifier
     * @return optional patient
     */
    Optional<Patient> findById(String patientId);

    /**
     * Returns all registered patients.
     *
     * @return unmodifiable collection of patients
     */
    Collection<Patient> findAll();
}
