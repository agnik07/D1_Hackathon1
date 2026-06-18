package com.healthcare.service;

import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;
import com.healthcare.repository.MutableVitalsRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.util.ValidationUtil;

/**
 * Handles patient registration and vitals capture.
 */
public final class PatientRegistrationService {

    private final PatientRepository patientRepository;
    private final MutableVitalsRepository vitalsRepository;

    /**
     * Creates the registration service.
     *
     * @param patientRepository patient store
     * @param vitalsRepository vitals store
     */
    public PatientRegistrationService(
            PatientRepository patientRepository,
            MutableVitalsRepository vitalsRepository) {
        if (patientRepository == null) {
            throw new IllegalArgumentException("patientRepository must be provided");
        }
        if (vitalsRepository == null) {
            throw new IllegalArgumentException("vitalsRepository must be provided");
        }
        this.patientRepository = patientRepository;
        this.vitalsRepository = vitalsRepository;
    }

    /**
     * Registers a new patient.
     *
     * @param patientId unique identifier
     * @param name display name
     * @return registered patient
     */
    public Patient registerPatient(String patientId, String name) {
        ValidationUtil.validatePatientRegistration(patientId, name);
        Patient patient = new Patient(patientId, name);
        patientRepository.save(patient);
        return patient;
    }

    /**
     * Captures vitals for an existing patient.
     *
     * @param patientId patient identifier
     * @param vitals vitals snapshot
     * @return patient with updated vitals
     */
    public Patient captureVitals(String patientId, Vitals vitals) {
        ValidationUtil.validateVitalsForDecision(vitals);
        Patient existing = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown patientId=" + patientId));

        vitalsRepository.saveVitals(patientId, vitals);
        Patient updated = existing.withUpdatedVitals(vitals);
        patientRepository.save(updated);
        return updated;
    }
}
