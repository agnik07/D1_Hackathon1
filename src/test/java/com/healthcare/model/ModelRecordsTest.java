package com.healthcare.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for domain model records.
 */
final class ModelRecordsTest {

    @Test
    void riskProfile_shouldValidateInput() {
        RiskProfile profile = new RiskProfile(
                Set.of(HereditaryCondition.DIABETES),
                25.0,
                List.of("Father: DIABETES")
        );
        assertEquals(1, profile.inheritedConditions().size());
    }

    @Test
    void riskProfile_shouldRejectInvalidScore() {
        assertThrows(IllegalArgumentException.class, () ->
                new RiskProfile(Set.of(), 150.0, List.of("invalid")));
    }

    @Test
    void familyMember_leafFactoryShouldCreateNode() {
        FamilyMember member = FamilyMember.leaf("M-1", "Father", Set.of(HereditaryCondition.CANCER));
        assertEquals("Father", member.name());
        assertEquals(1, member.conditions().size());
    }

    @Test
    void clinicalRecommendation_shouldRejectBlankText() {
        assertThrows(IllegalArgumentException.class, () -> new ClinicalRecommendation("  "));
    }
}
