package com.healthcare.recursion;

import com.healthcare.model.Patient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for hospital node structure.
 */
final class HospitalNodeTest {

    @Test
    void builder_shouldConstructNestedHierarchy() {
        Patient patient = new Patient("P-1", "Test");
        HospitalNode node = new HospitalNode.Builder("Hospital")
                .child(new HospitalNode.Builder("ICU")
                        .child(new HospitalNode("Bed1", patient))
                        .build())
                .build();

        assertEquals("Hospital", node.name());
        assertEquals(1, node.children().size());
        assertFalse(node.isLeaf());
        assertTrue(node.children().get(0).children().get(0).isLeaf());
    }
}
