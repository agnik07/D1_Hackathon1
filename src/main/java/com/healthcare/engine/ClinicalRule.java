package com.healthcare.engine;

import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.Vitals;

import java.util.Optional;

/**
 * Clinical rule contract.
 */
public interface ClinicalRule {

    /**
     * Evaluates a vitals snapshot.
     *
     * @param vitals current vitals snapshot
     * @return optional alert if rule triggers
     */
    Optional<ClinicalAlert> evaluate(Vitals vitals);
}

