package com.healthcare.service;

import com.healthcare.model.FamilyMember;
import com.healthcare.model.HereditaryCondition;
import com.healthcare.model.Patient;
import com.healthcare.model.RiskProfile;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for family history analysis.
 */
final class FamilyRiskAnalyzerTest {

    @Test
    void analyzeRecursive_shouldDetectInheritedConditions() {
        FamilyMember father = FamilyMember.leaf(
                "F-1", "Father", EnumSet.of(HereditaryCondition.DIABETES));
        Patient patient = new Patient("P-1", "Patient", null, father, null);

        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer();
        RiskProfile profile = analyzer.analyzeRecursive(patient);

        assertTrue(profile.inheritedConditions().contains(HereditaryCondition.DIABETES));
        assertFalse(profile.explanationPath().isEmpty());
    }

    @Test
    void allStrategies_shouldProduceConsistentConditionSets() {
        FamilyMember grandfather = FamilyMember.leaf(
                "GF-1", "Grandfather", EnumSet.of(HereditaryCondition.CARDIAC_DISEASE));
        FamilyMember father = new FamilyMember("F-1", "Father", Set.of(), grandfather, null);
        FamilyMember mother = FamilyMember.leaf("M-1", "Mother", EnumSet.of(HereditaryCondition.CANCER));
        Patient patient = new Patient("P-1", "Patient", null, father, mother);

        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer();
        RiskProfile recursive = analyzer.analyzeRecursive(patient);
        RiskProfile tail = analyzer.analyzeTailRecursive(patient);
        RiskProfile iterative = analyzer.analyzeIterative(patient);

        assertEquals(recursive.inheritedConditions(), tail.inheritedConditions());
        assertEquals(recursive.inheritedConditions(), iterative.inheritedConditions());
    }
}
