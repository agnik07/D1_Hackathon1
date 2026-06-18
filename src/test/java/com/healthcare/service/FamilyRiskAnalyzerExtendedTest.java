package com.healthcare.service;

import com.healthcare.model.FamilyMember;
import com.healthcare.model.HereditaryCondition;
import com.healthcare.model.Patient;
import com.healthcare.model.RiskProfile;
import com.healthcare.visualization.stack.CallStackMonitor;
import com.healthcare.visualization.tree.RecursionTreeRenderer;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Extended tests for family risk analysis strategies.
 */
final class FamilyRiskAnalyzerExtendedTest {

    @Test
    void tailRecursive_shouldBuildRecursionTree() {
        FamilyMember father = FamilyMember.leaf("F-1", "Father", EnumSet.of(HereditaryCondition.DIABETES));
        Patient patient = new Patient("P-1", "Patient", null, father, null);

        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer();
        RiskProfile profile = analyzer.analyzeTailRecursive(patient);

        assertFalse(profile.inheritedConditions().isEmpty());
        assertNotNull(analyzer.lastRecursionTree());

        RecursionTreeRenderer renderer = new RecursionTreeRenderer();
        assertTrue(renderer.renderConsole(analyzer.lastRecursionTree()).contains("Risk(Patient)"));
    }

    @Test
    void iterative_shouldUseCallStackMonitor() {
        FamilyMember mother = FamilyMember.leaf("M-1", "Mother", EnumSet.of(HereditaryCondition.CANCER));
        Patient patient = new Patient("P-1", "Patient", null, null, mother);

        CallStackMonitor monitor = new CallStackMonitor();
        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer(monitor);
        analyzer.analyzeIterative(patient);

        assertTrue(monitor.peakDepth() > 0);
        assertTrue(monitor.renderLog().contains("Estimated Memory"));
    }

    @Test
    void patient_withFamilyHistoryShouldReturnNewInstance() {
        Patient original = new Patient("P-1", "Alice");
        FamilyMember father = FamilyMember.leaf("F-1", "Father", Set.of());
        Patient updated = original.withFamilyHistory(father, null);

        assertTrue(original.father() == null);
        assertNotNull(updated.father());
    }
}
