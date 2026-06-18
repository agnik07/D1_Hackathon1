package com.healthcare.model;

/**
 * Immutable recommendation for a given clinical alert.
 *
 * @param text human-readable suggestion
 */
public record ClinicalRecommendation(String text) {
    /**
     * Creates a new recommendation.
     *
     * @param text recommendation text
     */
    public ClinicalRecommendation {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("text must be provided");
        }
    }
}

