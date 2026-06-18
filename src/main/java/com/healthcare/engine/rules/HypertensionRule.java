package com.healthcare.engine.rules;

import com.healthcare.engine.ClinicalRule;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.Vitals;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Triggers when blood pressure exceeds 140/90 mmHg.
 */
public final class HypertensionRule implements ClinicalRule {

    private static final String RULE_ID = "HYPERTENSION";
    private static final int SYSTOLIC_THRESHOLD = 140;
    private static final int DIASTOLIC_THRESHOLD = 90;

    @Override
    public Optional<ClinicalAlert> evaluate(Vitals vitals) {
        if (vitals.systolicBp() > SYSTOLIC_THRESHOLD || vitals.diastolicBp() > DIASTOLIC_THRESHOLD) {
            return Optional.of(new ClinicalAlert(
                    RULE_ID,
                    ClinicalAlert.Severity.HIGH,
                    "Elevated blood pressure: " + vitals.systolicBp() + "/" + vitals.diastolicBp() + " mmHg",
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
