package com.healthcare.engine.rules;

import com.healthcare.model.RiskLevel;

/**
 * Pure function rule for oxygen saturation risk assessment.
 */
public final class OxygenRule {

    private static final int CRITICAL_THRESHOLD = 92;
    private static final int WARNING_THRESHOLD = 95;

    /**
     * Evaluates SpO₂ risk deterministically.
     *
     * @param spo2Percent oxygen saturation percentage
     * @return risk level
     */
    public RiskLevel evaluate(int spo2Percent) {
        if (spo2Percent < CRITICAL_THRESHOLD) {
            return RiskLevel.CRITICAL;
        }
        if (spo2Percent < WARNING_THRESHOLD) {
            return RiskLevel.WARNING;
        }
        return RiskLevel.NORMAL;
    }
}
