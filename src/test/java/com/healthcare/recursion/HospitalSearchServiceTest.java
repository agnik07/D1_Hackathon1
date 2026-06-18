package com.healthcare.recursion;

import com.healthcare.model.Patient;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for recursive hospital search.
 */
final class HospitalSearchServiceTest {

    @Test
    void findPatient_shouldLocatePatientRecursively() {
        Patient target = new Patient("P-GW-1", "Patient3");
        HospitalNode hospital = new HospitalNode.Builder("Hospital")
                .child(new HospitalNode.Builder("ICU")
                        .child(new HospitalNode("Patient1", new Patient("P-ICU-1", "Patient1")))
                        .child(new HospitalNode("Patient2", new Patient("P-ICU-2", "Patient2")))
                        .build())
                .child(new HospitalNode.Builder("GeneralWard")
                        .child(new HospitalNode("Patient3", target))
                        .build())
                .build();

        HospitalSearchService service = new HospitalSearchService(hospital);
        Optional<Patient> found = service.findPatient("P-GW-1");

        assertTrue(found.isPresent());
        assertEquals("Patient3", found.get().name());
        assertTrue(service.getTraversalLogs().size() > 0);
    }
}
