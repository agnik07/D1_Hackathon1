package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;
import com.healthcare.util.TemperatureUtil;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when temperature exceeds the clinical fever threshold (100.4°F).
 */
public final class FeverRule implements ClinicalRule {

    private static final String RULE_ID = "FEVER";
    private static final double FEVER_THRESHOLD_F = 100.4;

    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        double tempF = TemperatureUtil.toFahrenheit(vitals.temperatureC());
        if (tempF > FEVER_THRESHOLD_F) {
            ClinicalAlert.Severity severity = tempF >= 102.0
                    ? ClinicalAlert.Severity.CRITICAL
                    : ClinicalAlert.Severity.MEDIUM;

            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    severity,
                    "High temperature: " + TemperatureUtil.formatFahrenheit(vitals.temperatureC()),
                    Instant.now(),
                    List.of(new ClinicalRecommendation("High temperature → Infection screening advised."))
            ));
        }
        return Optional.empty();
    }
}
