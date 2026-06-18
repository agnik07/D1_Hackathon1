package com.healthcare.visualization;

import com.healthcare.model.ClinicalAlert;
import com.healthcare.util.TimeUtil;

/**
 * Formats clinical alerts for display.
 */
public final class AlertFormatter {

    private AlertFormatter() {
    }

    /**
     * Formats an alert as a multiline string.
     *
     * @param alert alert to format
     * @return formatted string
     */
    public static String formatAlert(ClinicalAlert alert) {
        StringBuilder sb = new StringBuilder();
        sb.append("- [")
                .append(alert.severity())
                .append("] ")
                .append(alert.ruleId())
                .append(": ")
                .append(alert.message())
                .append("\n");
        sb.append("  time: ").append(TimeUtil.formatInstant(alert.timestamp())).append("\n");
        sb.append("  recommendations:\n");
        alert.recommendations().forEach(r -> sb.append("    * ").append(r.text()).append("\n"));
        return sb.toString();
    }
}

