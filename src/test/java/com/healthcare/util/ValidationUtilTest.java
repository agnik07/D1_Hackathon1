package com.healthcare.util;

import com.healthcare.model.Vitals;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for ValidationUtil.
 */
public final class ValidationUtilTest {

    /**
     * Ensures validation throws for null vitals.
     */
    @Test
    public void validateVitalsForDecision_shouldThrowForNull() {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateVitalsForDecision(null));
    }

    /**
     * Ensures validation does not throw for a valid vitals snapshot.
     */
    @Test
    public void validateVitalsForDecision_shouldNotThrowForValidVitals() {
        Vitals vitals = new Vitals(Instant.now(), 70, 98, 120, 70, 14, 36.5);
        ValidationUtil.validateVitalsForDecision(vitals);
    }
}

