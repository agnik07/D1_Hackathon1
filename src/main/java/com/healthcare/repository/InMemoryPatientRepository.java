package com.healthcare.repository;

import com.healthcare.model.Patient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Thread-safe in-memory repository for patient records.
 */
public final class InMemoryPatientRepository implements PatientRepository {

    private final ConcurrentMap<String, Patient> patientsById = new ConcurrentHashMap<>();

    /**
     * Creates an empty repository.
     */
    public InMemoryPatientRepository() {
    }

    /**
     * Creates a repository pre-populated with patients.
     *
     * @param patients initial patients
     */
    public InMemoryPatientRepository(Collection<Patient> patients) {
        if (patients != null) {
            patients.forEach(this::save);
        }
    }

    @Override
    public void save(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("patient must be provided");
        }
        patientsById.put(patient.patientId(), patient);
    }

    @Override
    public Optional<Patient> findById(String patientId) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        return Optional.ofNullable(patientsById.get(patientId));
    }

    @Override
    public Collection<Patient> findAll() {
        return List.copyOf(new ArrayList<>(patientsById.values()));
    }
}
