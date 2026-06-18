# Declarative vs Imperative Processing

This document compares imperative loop-based patient filtering with declarative stream-based alternatives in the Smart Patient Monitoring platform.

## Problem

The platform must identify critical patients from datasets of 1,000+ records efficiently while maintaining readable, maintainable code.

## Imperative Approach

```java
public List<Patient> getCriticalPatientsImperative() {
    List<Patient> criticalPatients = new ArrayList<>();
    for (Patient patient : patientRepository.findAll()) {
        Vitals vitals = patient.vitals();
        if (vitals != null && summaryService.determineStatus(vitals) == PatientStatus.CRITICAL) {
            criticalPatients.add(patient);
        }
    }
    return List.copyOf(criticalPatients);
}
```

**Characteristics:**
- Explicit mutable accumulator (`ArrayList`)
- Step-by-step control flow
- Easy to debug line-by-line
- ~12 lines of code

## Declarative Approach

```java
public List<Patient> getCriticalPatientsDeclarative() {
    return patientRepository.findAll().stream()
            .filter(p -> p.vitals() != null)
            .filter(p -> summaryService.determineStatus(p.vitals()) == PatientStatus.CRITICAL)
            .toList();
}
```

**Characteristics:**
- Pipeline of transformations
- No explicit mutable collection in business logic
- Concise expression of intent
- ~4 lines of code

## Comparison Output

| Metric | Imperative | Declarative |
|--------|------------|-------------|
| Execution Time | ~0.5–2 ms (1,000 patients) | ~0.5–2 ms (1,000 patients) |
| Lines of Code | 12 | 4 |
| Readability Score | 7/10 | 9/10 |

## Design Decision

Both approaches produce identical results. For batch analytics dashboards, the **declarative** approach is preferred for readability. For hot paths requiring early termination or complex branching, imperative loops may be clearer.

The `PatientAnalyticsService.compareCriticalPatientRetrieval()` method generates runtime comparison metrics at execution time.
