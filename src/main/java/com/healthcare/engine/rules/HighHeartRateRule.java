package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when heart rate is above a high threshold.
 */
public final class HighHeartRateRule implements ClinicalRule {

    private static final String RULE_ID = "HIGH_HEART_RATE";
    private static final int THRESHOLD_BPM = 120;

    /**
     * Evaluates the rule.
     *
     * @param vitals vitals snapshot
     * @return optional alert
     */
    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.heartRateBpm() > THRESHOLD_BPM) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.HIGH,
                    "Heart rate is high: " + vitals.heartRateBpm() + " bpm",
                    Instant.now(),
                    List.of(new ClinicalRecommendation("Assess patient clinically and monitor response."))
            ));
        }
        return Optional.empty();
    }
}

