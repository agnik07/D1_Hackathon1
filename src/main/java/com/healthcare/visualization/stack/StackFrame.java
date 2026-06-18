package com.healthcare.visualization.stack;

/**
 * Represents a single frame on the simulated call stack.
 *
 * @param methodName invoked method name
 * @param argumentDescription argument description
 * @param depth current recursion depth
 */
public record StackFrame(String methodName, String argumentDescription, int depth) {
    /**
     * Creates a validated stack frame.
     */
    public StackFrame {
        if (methodName == null || methodName.isBlank()) {
            throw new IllegalArgumentException("methodName must be provided");
        }
        if (argumentDescription == null || argumentDescription.isBlank()) {
            throw new IllegalArgumentException("argumentDescription must be provided");
        }
        if (depth < 0) {
            throw new IllegalArgumentException("depth must be >= 0");
        }
    }
}
