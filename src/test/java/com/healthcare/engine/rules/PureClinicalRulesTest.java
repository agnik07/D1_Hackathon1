package com.healthcare.engine.rules;

import com.healthcare.model.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for pure clinical rules.
 */
final class PureClinicalRulesTest {

    private final HeartRateRule heartRateRule = new HeartRateRule();
    private final TemperatureRule temperatureRule = new TemperatureRule();
    private final BloodPressureRule bloodPressureRule = new BloodPressureRule();
    private final OxygenRule oxygenRule = new OxygenRule();

    @Test
    void heartRateRule_shouldClassifyCriticalBradyAndTachy() {
        assertEquals(RiskLevel.CRITICAL, heartRateRule.evaluate(45));
        assertEquals(RiskLevel.CRITICAL, heartRateRule.evaluate(130));
        assertEquals(RiskLevel.NORMAL, heartRateRule.evaluate(82));
    }

    @Test
    void temperatureRule_shouldClassifyFever() {
        assertEquals(RiskLevel.CRITICAL, temperatureRule.evaluateFahrenheit(101.0));
        assertEquals(RiskLevel.NORMAL, temperatureRule.evaluateFahrenheit(98.6));
    }

    @Test
    void bloodPressureRule_shouldClassifyHypertension() {
        assertEquals(RiskLevel.CRITICAL, bloodPressureRule.evaluate(150, 80));
        assertEquals(RiskLevel.CRITICAL, bloodPressureRule.evaluate(120, 95));
        assertEquals(RiskLevel.NORMAL, bloodPressureRule.evaluate(120, 80));
    }

    @Test
    void oxygenRule_shouldClassifyHypoxemia() {
        assertEquals(RiskLevel.CRITICAL, oxygenRule.evaluate(90));
        assertEquals(RiskLevel.NORMAL, oxygenRule.evaluate(99));
    }
}
