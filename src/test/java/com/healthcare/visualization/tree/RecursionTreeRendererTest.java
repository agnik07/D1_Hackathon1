package com.healthcare.visualization.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for recursion tree rendering.
 */
final class RecursionTreeRendererTest {

    @Test
    void renderConsole_shouldProduceTreeStructure() {
        RecursionTreeNode root = new RecursionTreeNode("Risk(Patient)");
        RecursionTreeNode father = new RecursionTreeNode("Risk(Father)");
        father.addChild(new RecursionTreeNode("Risk(Grandfather)"));
        father.addChild(new RecursionTreeNode("Risk(Grandmother)"));
        root.addChild(father);
        root.addChild(new RecursionTreeNode("Risk(Mother)"));

        RecursionTreeRenderer renderer = new RecursionTreeRenderer();
        String console = renderer.renderConsole(root);
        String mermaid = renderer.renderMermaid(root);

        assertTrue(console.contains("Risk(Patient)"));
        assertTrue(console.contains("Risk(Father)"));
        assertTrue(mermaid.contains("```mermaid"));
        assertTrue(mermaid.contains("graph TD"));
    }
}
