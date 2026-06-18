package com.healthcare.model;

import java.time.Instant;

/**
 * Immutable snapshot of patient vitals.
 *
 * @param timestamp time of measurement
 * @param heartRateBpm heart rate in beats per minute
 * @param spo2Percent oxygen saturation (SpO2) in percent
 * @param systolicBp systolic blood pressure (mmHg)
 * @param diastolicBp diastolic blood pressure (mmHg)
 * @param respirationRateBpm respiration rate in breaths per minute
 * @param temperatureC body temperature in Celsius
 */
public record Vitals(
        Instant timestamp,
        int heartRateBpm,
        int spo2Percent,
        int systolicBp,
        int diastolicBp,
        int respirationRateBpm,
        double temperatureC
) {
    /**
     * Creates a new vitals snapshot.
     *
     * @throws IllegalArgumentException for invalid input
     */
    public Vitals {
        if (timestamp == null) {
            throw new IllegalArgumentException("timestamp must be provided");
        }
        if (heartRateBpm <= 0) {
            throw new IllegalArgumentException("heartRateBpm must be > 0");
        }
        if (spo2Percent < 0 || spo2Percent > 100) {
            throw new IllegalArgumentException("spo2Percent must be in [0, 100]");
        }
        if (systolicBp <= 0) {
            throw new IllegalArgumentException("systolicBp must be > 0");
        }
        if (diastolicBp <= 0) {
            throw new IllegalArgumentException("diastolicBp must be > 0");
        }
        if (respirationRateBpm <= 0) {
            throw new IllegalArgumentException("respirationRateBpm must be > 0");
        }
        if (temperatureC < 30.0 || temperatureC > 45.0) {
            throw new IllegalArgumentException("temperatureC seems outside realistic range [30, 45]");
        }
    }
}

