package com.healthcare.recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Node in a hierarchical hospital structure used for recursive patient search.
 */
public final class HospitalNode {

    private final String name;
    private final Object payload;
    private final List<HospitalNode> children;

    /**
     * Creates a department or ward node.
     *
     * @param name node name
     * @param children child nodes
     */
    public HospitalNode(String name, List<HospitalNode> children) {
        this(name, null, children);
    }

    /**
     * Creates a leaf node holding a payload (typically a {@link com.healthcare.model.Patient}).
     *
     * @param name node name
     * @param payload leaf payload
     */
    public HospitalNode(String name, Object payload) {
        this(name, payload, List.of());
    }

    private HospitalNode(String name, Object payload, List<HospitalNode> children) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be provided");
        }
        this.name = name;
        this.payload = payload;
        this.children = children == null ? List.of() : List.copyOf(children);
    }

    /**
     * @return node name
     */
    public String name() {
        return name;
    }

    /**
     * @return optional payload for leaf nodes
     */
    public Object payload() {
        return payload;
    }

    /**
     * @return unmodifiable child nodes
     */
    public List<HospitalNode> children() {
        return Collections.unmodifiableList(children);
    }

    /**
     * @return true when this node stores a payload
     */
    public boolean isLeaf() {
        return payload != null;
    }

    @Override
    public String toString() {
        return "HospitalNode{name='" + name + "', leaf=" + isLeaf() + ", children=" + children.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HospitalNode that)) {
            return false;
        }
        return name.equals(that.name) && Objects.equals(payload, that.payload) && children.equals(that.children);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, payload, children);
    }

    /**
     * Builder helper for nested hospital trees.
     */
    public static final class Builder {
        private final String name;
        private Object payload;
        private final List<HospitalNode> children = new ArrayList<>();

        public Builder(String name) {
            this.name = name;
        }

        public Builder payload(Object payload) {
            this.payload = payload;
            return this;
        }

        public Builder child(HospitalNode child) {
            children.add(child);
            return this;
        }

        public HospitalNode build() {
            return payload != null ? new HospitalNode(name, payload) : new HospitalNode(name, children);
        }
    }
}
