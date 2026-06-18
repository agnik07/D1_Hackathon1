package com.healthcare.recursion;

import com.healthcare.model.Patient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Recursively searches a hospital hierarchy for patients by identifier.
 */
public final class HospitalSearchService {

    private final HospitalNode root;
    private final List<String> traversalLogs = new ArrayList<>();

    /**
     * Creates the search service rooted at the hospital node.
     *
     * @param root hospital root node
     */
    public HospitalSearchService(HospitalNode root) {
        if (root == null) {
            throw new IllegalArgumentException("root must be provided");
        }
        this.root = root;
    }

    /**
     * Finds a patient recursively by identifier.
     *
     * @param patientId patient identifier
     * @return optional patient
     */
    public Optional<Patient> findPatient(String patientId) {
        traversalLogs.clear();
        return findPatientRecursive(root, patientId, 0);
    }

    /**
     * Returns traversal logs from the most recent search.
     *
     * @return unmodifiable traversal logs
     */
    public List<String> getTraversalLogs() {
        return Collections.unmodifiableList(traversalLogs);
    }

    private Optional<Patient> findPatientRecursive(HospitalNode node, String patientId, int depth) {
        String indent = "  ".repeat(depth);
        traversalLogs.add(indent + "VISIT → " + node.name());

        if (node.isLeaf() && node.payload() instanceof Patient patient) {
            if (patient.patientId().equals(patientId)) {
                traversalLogs.add(indent + "FOUND → " + patient.name() + " (" + patientId + ")");
                return Optional.of(patient);
            }
            return Optional.empty();
        }

        for (HospitalNode child : node.children()) {
            Optional<Patient> found = findPatientRecursive(child, patientId, depth + 1);
            if (found.isPresent()) {
                return found;
            }
        }
        return Optional.empty();
    }
}
