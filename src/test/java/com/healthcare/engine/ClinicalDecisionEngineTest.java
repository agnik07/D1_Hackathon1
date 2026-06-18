package com.healthcare.engine;

import com.healthcare.engine.rules.FeverRule;
import com.healthcare.engine.rules.HighHeartRateRule;
import com.healthcare.engine.rules.HypertensionRule;
import com.healthcare.engine.rules.LowBloodPressureRule;
import com.healthcare.engine.rules.LowSpO2Rule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.Vitals;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the clinical decision engine.
 */
public final class ClinicalDecisionEngineTest {

    /**
     * Ensures alerts are produced when rules trigger.
     */
    @Test
    public void shouldProduceAlertsWhenVitalsTriggerRules() {
        ClinicalDecisionEngine engine = new ClinicalDecisionEngine(List.of(
                new HighHeartRateRule(),
                new LowSpO2Rule(),
                new LowBloodPressureRule(),
                new HypertensionRule(),
                new FeverRule()
        ));

        Vitals vitals = new Vitals(
                Instant.now(),
                130, // HR
                88,  // SpO2
                85,  // systolic
                50,  // diastolic
                26,  // resp rate
                39.2 // temp
        );

        var decision = engine.decide(vitals);
        assertEquals(4, decision.alerts().size(), "Expected alerts for HR, SpO2, low BP, and fever");

        // Hypertension should NOT trigger here (systolic is low)
        boolean hasHypertension = decision.alerts().stream()
                .anyMatch(a -> a.ruleId().equals("HYPERTENSION"));
        assertEquals(false, hasHypertension);

        // Ensure high severity appears
        boolean hasHigh = decision.alerts().stream().anyMatch(a -> a.severity() == ClinicalAlert.Severity.HIGH);
        assertEquals(true, hasHigh);
    }

    /**
     * Ensures no alerts are produced when vitals are within safe range.
     */
    @Test
    public void shouldProduceNoAlertsWhenVitalsAreNormal() {
        ClinicalDecisionEngine engine = new ClinicalDecisionEngine(List.of(
                new HighHeartRateRule(),
                new LowSpO2Rule(),
                new LowBloodPressureRule(),
                new HypertensionRule(),
                new FeverRule()
        ));

        Vitals vitals = new Vitals(
                Instant.now(),
                80,
                98,
                120,
                75,
                16,
                36.7
        );

        var decision = engine.decide(vitals);
        assertEquals(0, decision.alerts().size());
    }
}

