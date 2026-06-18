package com.healthcare.model;

import java.util.List;
import java.util.Set;

/**
 * Immutable result of family history risk analysis.
 *
 * @param inheritedConditions conditions identified in ancestry
 * @param riskScore aggregated risk score (0.0–100.0)
 * @param explanationPath human-readable traversal path
 */
public record RiskProfile(
        Set<HereditaryCondition> inheritedConditions,
        double riskScore,
        List<String> explanationPath
) {
    /**
     * Creates a validated risk profile.
     */
    public RiskProfile {
        if (inheritedConditions == null) {
            throw new IllegalArgumentException("inheritedConditions must be provided");
        }
        inheritedConditions = Set.copyOf(inheritedConditions);
        if (riskScore < 0.0 || riskScore > 100.0) {
            throw new IllegalArgumentException("riskScore must be in [0, 100]");
        }
        if (explanationPath == null || explanationPath.isEmpty()) {
            throw new IllegalArgumentException("explanationPath must be provided");
        }
        explanationPath = List.copyOf(explanationPath);
    }
}
