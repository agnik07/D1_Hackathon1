package com.healthcare.engine.rules;

import com.healthcare.model.RiskLevel;

/**
 * Pure function rule for heart rate risk assessment.
 */
public final class HeartRateRule {

    private static final int CRITICAL_LOW = 50;
    private static final int CRITICAL_HIGH = 120;
    private static final int WARNING_LOW = 60;
    private static final int WARNING_HIGH = 100;

    /**
     * Evaluates heart rate risk deterministically.
     *
     * @param heartRateBpm heart rate in beats per minute
     * @return risk level
     */
    public RiskLevel evaluate(int heartRateBpm) {
        if (heartRateBpm < CRITICAL_LOW || heartRateBpm > CRITICAL_HIGH) {
            return RiskLevel.CRITICAL;
        }
        if (heartRateBpm < WARNING_LOW || heartRateBpm > WARNING_HIGH) {
            return RiskLevel.WARNING;
        }
        return RiskLevel.NORMAL;
    }
}
