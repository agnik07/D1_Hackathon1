package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when temperature is above fever threshold.
 */
public final class FeverRule implements ClinicalRule {

    private static final String RULE_ID = "FEVER";
    private static final double FEVER_THRESHOLD_C = 38.0;

    /**
     * Evaluates the rule.
     *
     * @param vitals vitals snapshot
     * @return optional alert
     */
    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.temperatureC() >= FEVER_THRESHOLD_C) {
            ClinicalAlert.Severity severity = vitals.temperatureC() >= 39.0
                    ? ClinicalAlert.Severity.HIGH
                    : ClinicalAlert.Severity.MODERATE;

            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    severity,
                    "Fever detected: " + vitals.temperatureC() + " °C",
                    Instant.now(),
                    List.of(new ClinicalRecommendation("Evaluate etiology and manage fever per protocol."))
            ));
        }
        return Optional.empty();
    }
}

