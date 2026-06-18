package com.healthcare.service;

import com.healthcare.engine.rules.BloodPressureRule;
import com.healthcare.engine.rules.HeartRateRule;
import com.healthcare.engine.rules.OxygenRule;
import com.healthcare.engine.rules.TemperatureRule;
import com.healthcare.model.Patient;
import com.healthcare.model.PatientStatus;
import com.healthcare.model.RiskLevel;
import com.healthcare.model.Vitals;
import com.healthcare.util.TemperatureUtil;
import com.healthcare.util.ValidationUtil;

/**
 * Generates formatted vital statistics summaries for patients.
 */
public final class PatientVitalsSummaryService {

    private final HeartRateRule heartRateRule = new HeartRateRule();
    private final TemperatureRule temperatureRule = new TemperatureRule();
    private final BloodPressureRule bloodPressureRule = new BloodPressureRule();
    private final OxygenRule oxygenRule = new OxygenRule();

    /**
     * Builds a formatted summary for the given patient.
     *
     * @param patient patient with captured vitals
     * @return formatted summary text
     */
    public String generateSummary(Patient patient) {
        ValidationUtil.validatePatientHasVitals(patient);
        Vitals vitals = patient.vitals();
        PatientStatus status = determineStatus(vitals);

        StringBuilder sb = new StringBuilder();
        sb.append("Patient: ").append(patient.name()).append('\n');
        sb.append('\n');
        sb.append("Heart Rate: ").append(vitals.heartRateBpm()).append(" bpm\n");
        sb.append("Blood Pressure: ")
                .append(vitals.systolicBp()).append('/').append(vitals.diastolicBp())
                .append(" mmHg\n");
        sb.append("Temperature: ").append(TemperatureUtil.formatFahrenheit(vitals.temperatureC())).append('\n');
        sb.append("SpO₂: ").append(vitals.spo2Percent()).append("%\n");
        sb.append('\n');
        sb.append("Status: ").append(status);
        return sb.toString();
    }

    /**
     * Determines overall patient status from vitals using pure rules.
     *
     * @param vitals vitals snapshot
     * @return patient status
     */
    public PatientStatus determineStatus(Vitals vitals) {
        RiskLevel hr = heartRateRule.evaluate(vitals.heartRateBpm());
        RiskLevel temp = temperatureRule.evaluateFahrenheit(TemperatureUtil.toFahrenheit(vitals.temperatureC()));
        RiskLevel bp = bloodPressureRule.evaluate(vitals.systolicBp(), vitals.diastolicBp());
        RiskLevel o2 = oxygenRule.evaluate(vitals.spo2Percent());

        if (hr == RiskLevel.CRITICAL || temp == RiskLevel.CRITICAL
                || bp == RiskLevel.CRITICAL || o2 == RiskLevel.CRITICAL) {
            return PatientStatus.CRITICAL;
        }
        if (hr == RiskLevel.WARNING || temp == RiskLevel.WARNING
                || bp == RiskLevel.WARNING || o2 == RiskLevel.WARNING) {
            return PatientStatus.WARNING;
        }
        return PatientStatus.STABLE;
    }
}
