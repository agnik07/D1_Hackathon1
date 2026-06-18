package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when SpO₂ is below 92%.
 */
public final class LowSpO2Rule implements ClinicalRule {

    private static final String RULE_ID = "LOW_SPO2";
    private static final int THRESHOLD_PERCENT = 92;

    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.spo2Percent() < THRESHOLD_PERCENT) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.CRITICAL,
                    "Oxygen saturation is low: " + vitals.spo2Percent() + "%",
                    Instant.now(),
                    List.of(new ClinicalRecommendation("Low SpO₂ → Oxygen support assessment required."))
            ));
        }
        return Optional.empty();
    }
}
