package com.healthcare.model;

import java.util.Collections;
import java.util.Set;

/**
 * Immutable node in a family ancestry tree.
 *
 * @param memberId unique member identifier
 * @param name display name
 * @param conditions hereditary conditions for this member
 * @param father paternal parent (nullable)
 * @param mother maternal parent (nullable)
 */
public record FamilyMember(
        String memberId,
        String name,
        Set<HereditaryCondition> conditions,
        FamilyMember father,
        FamilyMember mother
) {
    /**
     * Creates a validated family member node.
     */
    public FamilyMember {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("memberId must be provided");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be provided");
        }
        conditions = conditions == null ? Set.of() : Set.copyOf(conditions);
    }

    /**
     * Creates a leaf family member without parents.
     *
     * @param memberId unique identifier
     * @param name display name
     * @param conditions associated conditions
     * @return leaf node
     */
    public static FamilyMember leaf(String memberId, String name, Set<HereditaryCondition> conditions) {
        return new FamilyMember(memberId, name, conditions, null, null);
    }

    /**
     * Returns an unmodifiable view of conditions.
     *
     * @return conditions set
     */
    public Set<HereditaryCondition> conditions() {
        return Collections.unmodifiableSet(conditions);
    }
}
