package com.healthcare.visualization;

import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.Patient;

/**
 * Renders clinical decisions to console text.
 */
public final class DecisionConsoleRenderer {

    /**
     * Renders the decision for a patient.
     *
     * @param decision decision to render
     * @param patient patient context
     * @return formatted string for console
     */
    public String render(ClinicalDecision decision, Patient patient) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Clinical Decision Support ===\n");
        sb.append("patient: ").append(patient.name()).append(" (" + patient.patientId() + ")\n");
        sb.append("summary: ").append(decision.summary()).append("\n");
        sb.append("alerts: ").append(decision.alerts().size()).append("\n");

        if (decision.alerts().isEmpty()) {
            sb.append("(no alerts)\n");
        } else {
            for (var alert : decision.alerts()) {
                sb.append(AlertFormatter.formatAlert(alert));
            }
        }
        return sb.toString();
    }
}

