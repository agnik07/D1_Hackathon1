package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when heart rate is below the bradycardia threshold.
 */
public final class LowHeartRateRule implements ClinicalRule {

    private static final String RULE_ID = "LOW_HEART_RATE";
    private static final int THRESHOLD_BPM = 50;

    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.heartRateBpm() < THRESHOLD_BPM) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.CRITICAL,
                    "Bradycardia detected: " + vitals.heartRateBpm() + " bpm",
                    Instant.now(),
                    List.of(new ClinicalRecommendation("Assess hemodynamic stability and consider ECG."))
            ));
        }
        return Optional.empty();
    }
}
