package com.healthcare.model;

/**
 * Represents a patient identity with optional vitals and family history.
 *
 * <p>This record is immutable. Use {@link #withUpdatedVitals(Vitals)} to produce
 * updated snapshots without mutation.
 *
 * @param patientId unique patient identifier
 * @param name display name
 * @param vitals latest vitals snapshot (nullable until captured)
 * @param father paternal family member for ancestry analysis (nullable)
 * @param mother maternal family member for ancestry analysis (nullable)
 */
public record Patient(
        String patientId,
        String name,
        Vitals vitals,
        FamilyMember father,
        FamilyMember mother
) {
    /**
     * Creates a patient with identity only.
     *
     * @param patientId unique patient identifier
     * @param name display name
     */
    public Patient(String patientId, String name) {
        this(patientId, name, null, null, null);
    }

    /**
     * Creates a validated patient record.
     */
    public Patient {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("patientId must be provided");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be provided");
        }
    }

    /**
     * Returns a new patient with updated vitals.
     *
     * @param updatedVitals new vitals snapshot
     * @return new immutable patient instance
     */
    public Patient withUpdatedVitals(Vitals updatedVitals) {
        if (updatedVitals == null) {
            throw new IllegalArgumentException("updatedVitals must be provided");
        }
        return new Patient(patientId, name, updatedVitals, father, mother);
    }

    /**
     * Returns a new patient with updated family history.
     *
     * @param updatedFather paternal family member
     * @param updatedMother maternal family member
     * @return new immutable patient instance
     */
    public Patient withFamilyHistory(FamilyMember updatedFather, FamilyMember updatedMother) {
        return new Patient(patientId, name, vitals, updatedFather, updatedMother);
    }
}
