package com.healthcare;

import com.healthcare.engine.ClinicalDecisionEngine;
import com.healthcare.engine.rules.FeverRule;
import com.healthcare.engine.rules.HighHeartRateRule;
import com.healthcare.engine.rules.HypertensionRule;
import com.healthcare.engine.rules.LowBloodPressureRule;
import com.healthcare.engine.rules.LowSpO2Rule;
import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.ClinicalRecommendation;
import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;
import com.healthcare.repository.InMemoryVitalsRepository;
import com.healthcare.repository.VitalsRepository;
import com.healthcare.service.ClinicalDecisionService;
import com.healthcare.visualization.DecisionConsoleRenderer;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Application entry point.
 */
public final class Main {

    private Main() {
    }

    /**
     * Runs a simple end-to-end demo.
     *
     * @param args CLI args (unused)
     */
    public static void main(String[] args) {
        Patient patient = new Patient("P-1001", "Demo Patient");

        VitalsRepository vitalsRepository = new InMemoryVitalsRepository(
                Map.of(patient.patientId(), new Vitals(
                        Instant.now(),
                        122,  // heart rate
                        91,   // spO2
                        86,   // systolic
                        54,   // diastolic
                        24,   // resp rate
                        38.6  // temperature
                ))
        );

        ClinicalDecisionEngine engine = new ClinicalDecisionEngine(
                List.of(
                        new HighHeartRateRule(),
                        new LowSpO2Rule(),
                        new LowBloodPressureRule(),
                        new HypertensionRule(),
                        new FeverRule()
                )
        );

        ClinicalDecisionService decisionService = new ClinicalDecisionService(vitalsRepository, engine);

        ClinicalDecision decision = decisionService.decide(patient.patientId());

        DecisionConsoleRenderer renderer = new DecisionConsoleRenderer();
        System.out.println(renderer.render(decision, patient));

        // Also demonstrate recommendation objects (compile-time check for model usage)
        for (ClinicalAlert alert : decision.alerts()) {
            for (ClinicalRecommendation rec : alert.recommendations()) {
                if (rec != null) {
                    // no-op - demonstration
                }
            }
        }
    }
}

