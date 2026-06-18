package com.healthcare.model;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for immutable patient updates.
 */
final class PatientImmutabilityTest {

    @Test
    void withUpdatedVitals_shouldReturnNewInstanceWithoutMutation() {
        Patient original = new Patient("P-1", "Alice");
        Vitals vitals = new Vitals(Instant.now(), 80, 98, 120, 80, 16, 37.0);

        Patient updated = original.withUpdatedVitals(vitals);

        assertNull(original.vitals());
        assertEquals(vitals, updated.vitals());
        assertNotSame(original, updated);
    }
}
