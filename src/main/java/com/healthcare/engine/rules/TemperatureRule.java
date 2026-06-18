package com.healthcare.engine.rules;

import com.healthcare.model.RiskLevel;

/**
 * Pure function rule for temperature risk assessment.
 */
public final class TemperatureRule {

    private static final double CRITICAL_F = 100.4;
    private static final double WARNING_F = 99.5;

    /**
     * Evaluates temperature risk from Fahrenheit value.
     *
     * @param temperatureF temperature in Fahrenheit
     * @return risk level
     */
    public RiskLevel evaluateFahrenheit(double temperatureF) {
        if (temperatureF > CRITICAL_F) {
            return RiskLevel.CRITICAL;
        }
        if (temperatureF > WARNING_F) {
            return RiskLevel.WARNING;
        }
        return RiskLevel.NORMAL;
    }

    /**
     * Evaluates temperature risk from Celsius value.
     *
     * @param temperatureC temperature in Celsius
     * @return risk level
     */
    public RiskLevel evaluateCelsius(double temperatureC) {
        double fahrenheit = (temperatureC * 9.0 / 5.0) + 32.0;
        return evaluateFahrenheit(fahrenheit);
    }
}
