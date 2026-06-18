package com.healthcare.util;

import com.healthcare.model.Vitals;

/**
 * Validation utilities.
 */
public final class ValidationUtil {

    private ValidationUtil() {
    }

    /**
     * Validates that a vitals snapshot is usable by the engine.
     *
     * @param vitals snapshot to validate
     * @throws IllegalArgumentException if invalid
     */
    public static void validateVitalsForDecision(Vitals vitals) {
        if (vitals == null) {
            throw new IllegalArgumentException("vitals must be provided");
        }
        // Vitals record already performs basic validation in its canonical constructor.
        if (vitals.timestamp() == null) {
            throw new IllegalArgumentException("vitals.timestamp must be provided");
        }
    }
}

