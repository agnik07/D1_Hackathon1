package com.healthcare.visualization.tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Node in a recursion tree used for visualization of ancestry analysis.
 */
public final class RecursionTreeNode {

    private final String label;
    private final List<RecursionTreeNode> children = new ArrayList<>();

    /**
     * Creates a tree node.
     *
     * @param label node label
     */
    public RecursionTreeNode(String label) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("label must be provided");
        }
        this.label = label;
    }

    /**
     * @return node label
     */
    public String label() {
        return label;
    }

    /**
     * Adds a child node.
     *
     * @param child child node
     * @return this node for chaining
     */
    public RecursionTreeNode addChild(RecursionTreeNode child) {
        children.add(child);
        return this;
    }

    /**
     * @return unmodifiable children
     */
    public List<RecursionTreeNode> children() {
        return Collections.unmodifiableList(children);
    }
}
