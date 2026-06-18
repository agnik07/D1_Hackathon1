package com.healthcare.visualization;

import com.healthcare.model.PatientStatus;
import com.healthcare.service.PatientProcessingEngine;
import com.healthcare.util.AnsiColor;

/**
 * Renders a console dashboard with monitoring statistics.
 */
public final class MonitoringDashboard {

    private final PatientProcessingEngine processingEngine;

    /**
     * Creates the dashboard renderer.
     *
     * @param processingEngine iterative processing engine
     */
    public MonitoringDashboard(PatientProcessingEngine processingEngine) {
        if (processingEngine == null) {
            throw new IllegalArgumentException("processingEngine must be provided");
        }
        this.processingEngine = processingEngine;
    }

    /**
     * Renders the monitoring dashboard.
     *
     * @return formatted dashboard text
     */
    public String render() {
        long total = processingEngine.totalPatients();
        long critical = processingEngine.countCriticalPatients();
        long warning = processingEngine.countPatientsByStatus(PatientStatus.WARNING);
        long stable = processingEngine.countPatientsByStatus(PatientStatus.STABLE);
        double avgHr = processingEngine.calculateAverageHeartRate();
        double avgTemp = processingEngine.calculateAverageTemperature();

        String header = AnsiColor.colorize("==============================", AnsiColor.CYAN);
        String title = AnsiColor.colorize("SMART PATIENT MONITORING", AnsiColor.BOLD);
        String footer = AnsiColor.colorize("==============================", AnsiColor.CYAN);

        return header + "\n"
                + title + "\n"
                + footer + "\n\n"
                + "Total Patients: " + total + "\n"
                + AnsiColor.colorize("Critical Alerts: " + critical, AnsiColor.RED) + "\n\n"
                + "Risk Distribution:\n"
                + AnsiColor.colorize("NORMAL: " + stable, AnsiColor.GREEN) + "\n"
                + AnsiColor.colorize("WARNING: " + warning, AnsiColor.YELLOW) + "\n"
                + AnsiColor.colorize("CRITICAL: " + critical, AnsiColor.RED) + "\n\n"
                + "Average Heart Rate: " + String.format("%.1f bpm", avgHr) + "\n"
                + "Average Temperature: " + String.format("%.1f°C", avgTemp) + "\n";
    }
}
