package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when systolic blood pressure is low.
 */
public final class LowBloodPressureRule implements ClinicalRule {

    private static final String RULE_ID = "LOW_BLOOD_PRESSURE";
    private static final int SYSTOLIC_THRESHOLD = 90;

    /**
     * Evaluates the rule.
     *
     * @param vitals vitals snapshot
     * @return optional alert
     */
    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.systolicBp() < SYSTOLIC_THRESHOLD) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.HIGH,
                    "Low blood pressure: " + vitals.systolicBp() + "/" + vitals.diastolicBp() + " mmHg",
                    Instant.now(),
                    List.of(
                            new ClinicalRecommendation("Assess perfusion and consider IV fluids/pressors per protocol."),
                            new ClinicalRecommendation("Repeat blood pressure measurement to confirm trend.")
                    )
            ));
        }
        return Optional.empty();
    }
}

