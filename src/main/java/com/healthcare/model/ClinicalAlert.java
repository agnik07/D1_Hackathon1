package com.healthcare.model;

import java.time.Instant;
import java.util.List;

/**
 * Immutable representation of a clinical alert produced by rules.
 *
 * @param ruleId identifier for the producing rule
 * @param severity severity level (e.g., LOW, MODERATE, HIGH)
 * @param message human-readable description
 * @param timestamp time of alert creation
 * @param recommendations recommended actions
 */
public record ClinicalAlert(
        String ruleId,
        Severity severity,
        String message,
        Instant timestamp,
        List<ClinicalRecommendation> recommendations
) {

    /**
     * Severity levels for alerts.
     */
    public enum Severity {
        LOW,
        MODERATE,
        HIGH
    }

    /**
     * Creates a new clinical alert.
     *
     * @throws IllegalArgumentException for invalid input
     */
    public ClinicalAlert {
        if (ruleId == null || ruleId.isBlank()) {
            throw new IllegalArgumentException("ruleId must be provided");
        }
        if (severity == null) {
            throw new IllegalArgumentException("severity must be provided");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must be provided");
        }
        if (timestamp == null) {
            throw new IllegalArgumentException("timestamp must be provided");
        }
        if (recommendations == null || recommendations.isEmpty()) {
            throw new IllegalArgumentException("recommendations must be provided");
        }
        recommendations = List.copyOf(recommendations);
    }
}

