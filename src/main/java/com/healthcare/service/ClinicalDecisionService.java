package com.healthcare.service;

import com.healthcare.engine.ClinicalDecisionEngine;
import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.Vitals;
import com.healthcare.repository.VitalsRepository;
import com.healthcare.util.ValidationUtil;

/**
 * Service coordinating the clinical decision-making workflow.
 */
public final class ClinicalDecisionService {

    private final VitalsRepository vitalsRepository;
    private final ClinicalDecisionEngine decisionEngine;

    /**
     * Creates the decision service.
     *
     * @param vitalsRepository repository for vitals
     * @param decisionEngine rules engine
     */
    public ClinicalDecisionService(VitalsRepository vitalsRepository, ClinicalDecisionEngine decisionEngine) {
        if (vitalsRepository == null) {
            throw new IllegalArgumentException("vitalsRepository must be provided");
        }
        if (decisionEngine == null) {
            throw new IllegalArgumentException("decisionEngine must be provided");
        }
        this.vitalsRepository = vitalsRepository;
        this.decisionEngine = decisionEngine;
    }

    /**
     * Computes a clinical decision for the given patient.
     *
     * @param patientId patient identifier
     * @return clinical decision
     */
    public ClinicalDecision decide(String patientId) {
        Vitals vitals = vitalsRepository.getLatestVitals(patientId);
        ValidationUtil.validateVitalsForDecision(vitals);
        return decisionEngine.decide(vitals);
    }
}

