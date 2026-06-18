package com.healthcare.engine.rules;

import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.Vitals;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for clinical alert rules.
 */
final class ClinicalAlertRulesTest {

    @Test
    void lowHeartRateRule_shouldTriggerBelow50() {
        LowHeartRateRule rule = new LowHeartRateRule();
        Vitals vitals = new Vitals(Instant.now(), 45, 98, 120, 80, 16, 37.0);

        ClinicalAlert alert = rule.evaluate(vitals).orElseThrow();
        assertEquals("LOW_HEART_RATE", alert.ruleId());
        assertEquals(ClinicalAlert.Severity.CRITICAL, alert.severity());
    }

    @Test
    void hypertensionRule_shouldTriggerAbove140Over90() {
        HypertensionRule rule = new HypertensionRule();
        Vitals vitals = new Vitals(Instant.now(), 80, 98, 150, 80, 16, 37.0);

        assertTrue(rule.evaluate(vitals).isPresent());
    }

    @Test
    void lowSpO2Rule_shouldTriggerBelow92() {
        LowSpO2Rule rule = new LowSpO2Rule();
        Vitals vitals = new Vitals(Instant.now(), 80, 88, 120, 80, 16, 37.0);

        ClinicalAlert alert = rule.evaluate(vitals).orElseThrow();
        assertTrue(alert.recommendations().stream()
                .anyMatch(r -> r.text().contains("Oxygen support")));
    }

    @Test
    void feverRule_shouldTriggerAbove100Point4F() {
        FeverRule rule = new FeverRule();
        Vitals vitals = new Vitals(Instant.now(), 80, 98, 120, 80, 16, 38.5);

        assertTrue(rule.evaluate(vitals).isPresent());
    }

    @Test
    void lowBloodPressureRule_shouldTriggerForHypotension() {
        LowBloodPressureRule rule = new LowBloodPressureRule();
        Vitals vitals = new Vitals(Instant.now(), 80, 98, 85, 50, 16, 37.0);

        assertTrue(rule.evaluate(vitals).isPresent());
    }
}
