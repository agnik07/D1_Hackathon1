package com.healthcare.model;

import java.time.Instant;
import java.util.List;

/**
 * Immutable decision result including alerts and recommendations.
 *
 * @param decisionTimestamp time of decision
 * @param alerts triggered clinical alerts
 * @param summary brief overall summary
 */
public record ClinicalDecision(
        Instant decisionTimestamp,
        List<ClinicalAlert> alerts,
        String summary
) {
    /**
     * Creates a new clinical decision.
     *
     * @throws IllegalArgumentException for invalid input
     */
    public ClinicalDecision {
        if (decisionTimestamp == null) {
            throw new IllegalArgumentException("decisionTimestamp must be provided");
        }
        if (alerts == null) {
            throw new IllegalArgumentException("alerts must be provided");
        }
        alerts = List.copyOf(alerts);
        if (summary == null || summary.isBlank()) {
            throw new IllegalArgumentException("summary must be provided");
        }
    }
}

