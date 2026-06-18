package com.healthcare.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Unit tests for utility classes.
 */
final class UtilityClassesTest {

    @Test
    void timeUtil_shouldHandleNullInstant() {
        assertEquals("(unknown)", TimeUtil.formatInstant(null));
    }

    @Test
    void ansiColor_shouldReturnPlainTextWhenDisabled() {
        System.setProperty("com.healthcare.disableAnsi", "true");
        try {
            assertEquals("test", AnsiColor.colorize("test", AnsiColor.RED));
        } finally {
            System.clearProperty("com.healthcare.disableAnsi");
        }
    }

    @Test
    void temperatureRule_warningBand() {
        com.healthcare.engine.rules.TemperatureRule rule = new com.healthcare.engine.rules.TemperatureRule();
        assertEquals(com.healthcare.model.RiskLevel.WARNING, rule.evaluateFahrenheit(100.0));
    }

    @Test
    void heartRateRule_warningBand() {
        com.healthcare.engine.rules.HeartRateRule rule = new com.healthcare.engine.rules.HeartRateRule();
        assertEquals(com.healthcare.model.RiskLevel.WARNING, rule.evaluate(105));
    }

    @Test
    void oxygenRule_warningBand() {
        com.healthcare.engine.rules.OxygenRule rule = new com.healthcare.engine.rules.OxygenRule();
        assertEquals(com.healthcare.model.RiskLevel.WARNING, rule.evaluate(93));
    }

    @Test
    void bloodPressureRule_warningBand() {
        com.healthcare.engine.rules.BloodPressureRule rule = new com.healthcare.engine.rules.BloodPressureRule();
        assertEquals(com.healthcare.model.RiskLevel.WARNING, rule.evaluate(135, 80));
    }
}
