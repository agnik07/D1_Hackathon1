package com.healthcare.engine;

import com.healthcare.model.ClinicalAlert;
import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.Vitals;
import com.healthcare.util.TimeUtil;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Rule-based engine producing clinical decisions.
 */
public final class ClinicalDecisionEngine {

    private final List<ClinicalRule> rules;

    /**
     * Creates the engine.
     *
     * @param rules rules to apply
     */
    public ClinicalDecisionEngine(List<ClinicalRule> rules) {
        if (rules == null) {
            throw new IllegalArgumentException("rules must be provided");
        }
        this.rules = List.copyOf(rules);
    }

    /**
     * Computes a clinical decision for given vitals.
     *
     * @param vitals vitals snapshot
     * @return clinical decision
     */
    public ClinicalDecision decide(Vitals vitals) {
        Objects.requireNonNull(vitals, "vitals must be provided");

        List<ClinicalAlert> alerts = new ArrayList<>();
        for (ClinicalRule rule : rules) {
            rule.evaluate(vitals).ifPresent(alerts::add);
        }

        alerts.sort(Comparator.comparing(a -> a.severity().ordinal()).reversed());

        String summary;
        if (alerts.isEmpty()) {
            summary = "No alerts detected for vitals.";
        } else {
            summary = "Detected " + alerts.size() + " alert(s). Latest decision computed at "
                    + TimeUtil.formatInstant(Instant.now()) + ".";
        }

        return new ClinicalDecision(Instant.now(), List.copyOf(alerts), summary);
    }
}

