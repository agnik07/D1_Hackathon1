package com.healthcare.visualization.tree;

/**
 * Renders recursion trees to console and Mermaid formats.
 */
public final class RecursionTreeRenderer {

    private int mermaidIdCounter = 0;

    /**
     * Renders a console tree representation.
     *
     * @param root tree root
     * @return console output
     */
    public String renderConsole(RecursionTreeNode root) {
        StringBuilder sb = new StringBuilder();
        renderConsoleRecursive(root, "", true, sb);
        return sb.toString();
    }

    private void renderConsoleRecursive(RecursionTreeNode node, String prefix, boolean isLast, StringBuilder sb) {
        sb.append(prefix);
        sb.append(isLast ? "└── " : "├── ");
        sb.append(node.label()).append('\n');

        var children = node.children();
        for (int i = 0; i < children.size(); i++) {
            boolean childLast = i == children.size() - 1;
            String childPrefix = prefix + (isLast ? "    " : "│   ");
            renderConsoleRecursive(children.get(i), childPrefix, childLast, sb);
        }
    }

    /**
     * Renders a Mermaid diagram representation.
     *
     * @param root tree root
     * @return mermaid markdown
     */
    public String renderMermaid(RecursionTreeNode root) {
        mermaidIdCounter = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("```mermaid\ngraph TD\n");
        renderMermaidRecursive(root, null, sb);
        sb.append("```\n");
        return sb.toString();
    }

    private String renderMermaidRecursive(RecursionTreeNode node, String parentId, StringBuilder sb) {
        String nodeId = "N" + (++mermaidIdCounter);
        sb.append("    ").append(nodeId).append("[\"").append(escape(node.label())).append("\"]\n");
        if (parentId != null) {
            sb.append("    ").append(parentId).append(" --> ").append(nodeId).append('\n');
        }
        for (RecursionTreeNode child : node.children()) {
            renderMermaidRecursive(child, nodeId, sb);
        }
        return nodeId;
    }

    private static String escape(String value) {
        return value.replace("\"", "\\\"");
    }
}
