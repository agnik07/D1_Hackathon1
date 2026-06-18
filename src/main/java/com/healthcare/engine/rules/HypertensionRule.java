package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when systolic blood pressure is above a high threshold.
 */
public final class HypertensionRule implements ClinicalRule {

    private static final String RULE_ID = "HYPERTENSION";
    private static final int SYSTOLIC_THRESHOLD = 180;

    /**
     * Evaluates the rule.
     *
     * @param vitals vitals snapshot
     * @return optional alert
     */
    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.systolicBp() > SYSTOLIC_THRESHOLD) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.MODERATE,
                    "Systolic blood pressure is elevated: " + vitals.systolicBp() + " mmHg",
                    Instant.now(),
                    List.of(
                            new ClinicalRecommendation("Assess for hypertensive urgency/emergency signs."),
                            new ClinicalRecommendation("Follow institutional blood pressure management protocol.")
                    )
            ));
        }
        return Optional.empty();
    }
}

