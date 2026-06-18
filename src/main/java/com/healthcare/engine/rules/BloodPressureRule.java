package com.healthcare.engine.rules;

import com.healthcare.model.RiskLevel;

/**
 * Pure function rule for blood pressure risk assessment.
 */
public final class BloodPressureRule {

    private static final int CRITICAL_SYSTOLIC = 140;
    private static final int CRITICAL_DIASTOLIC = 90;
    private static final int WARNING_SYSTOLIC = 130;
    private static final int WARNING_DIASTOLIC = 85;

    /**
     * Evaluates blood pressure risk deterministically.
     *
     * @param systolic systolic pressure in mmHg
     * @param diastolic diastolic pressure in mmHg
     * @return risk level
     */
    public RiskLevel evaluate(int systolic, int diastolic) {
        if (systolic > CRITICAL_SYSTOLIC || diastolic > CRITICAL_DIASTOLIC) {
            return RiskLevel.CRITICAL;
        }
        if (systolic > WARNING_SYSTOLIC || diastolic > WARNING_DIASTOLIC) {
            return RiskLevel.WARNING;
        }
        return RiskLevel.NORMAL;
    }
}
