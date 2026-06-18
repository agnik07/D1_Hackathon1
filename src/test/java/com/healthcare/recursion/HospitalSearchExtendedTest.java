package com.healthcare.recursion;

import com.healthcare.model.Patient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Additional hospital search tests.
 */
final class HospitalSearchExtendedTest {

    @Test
    void findPatient_shouldReturnEmptyWhenNotFound() {
        HospitalNode root = new HospitalNode.Builder("Hospital").build();
        HospitalSearchService service = new HospitalSearchService(root);

        assertFalse(service.findPatient("MISSING").isPresent());
        assertTrue(service.getTraversalLogs().stream().anyMatch(l -> l.contains("VISIT")));
    }

    @Test
    void hospitalNode_leafConstructorShouldMarkLeaf() {
        Patient patient = new Patient("P-1", "Test");
        HospitalNode leaf = new HospitalNode("Bed", patient);
        assertTrue(leaf.isLeaf());
    }
}
