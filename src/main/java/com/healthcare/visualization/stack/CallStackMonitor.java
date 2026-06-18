package com.healthcare.visualization.stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * Tracks simulated call stack behavior during recursive analysis.
 */
public final class CallStackMonitor {

    public static final int BYTES_PER_FRAME = 96;

    private final Deque<StackFrame> stack = new ConcurrentLinkedDeque<>();
    private final List<String> eventLog = Collections.synchronizedList(new ArrayList<>());
    private int peakDepth = 0;

    /**
     * Records a method push onto the stack.
     *
     * @param methodName method name
     * @param argumentDescription argument description
     */
    public void push(String methodName, String argumentDescription) {
        StackFrame frame = new StackFrame(methodName, argumentDescription, stack.size());
        stack.push(frame);
        peakDepth = Math.max(peakDepth, stack.size());
        eventLog.add("PUSH → " + methodName + "(" + argumentDescription + ")");
    }

    /**
     * Records a method pop from the stack.
     *
     * @param methodName method name
     * @param argumentDescription argument description
     */
    public void pop(String methodName, String argumentDescription) {
        if (!stack.isEmpty()) {
            stack.pop();
        }
        eventLog.add("POP ← " + methodName + "(" + argumentDescription + ")");
    }

    /**
     * @return current stack depth
     */
    public int currentDepth() {
        return stack.size();
    }

    /**
     * @return peak stack depth observed
     */
    public int peakDepth() {
        return peakDepth;
    }

    /**
     * Estimates memory usage based on peak depth.
     *
     * @return estimated bytes
     */
    public long estimatedMemoryBytes() {
        return (long) peakDepth * BYTES_PER_FRAME;
    }

    /**
     * Resets monitor state.
     */
    public void reset() {
        stack.clear();
        eventLog.clear();
        peakDepth = 0;
    }

    /**
     * @return immutable event log
     */
    public List<String> eventLog() {
        return List.copyOf(eventLog);
    }

    /**
     * Renders the event log as text.
     *
     * @return formatted log
     */
    public String renderLog() {
        StringBuilder sb = new StringBuilder();
        sb.append("Call Stack Monitor Report\n");
        sb.append("Current Depth: ").append(currentDepth()).append('\n');
        sb.append("Peak Depth: ").append(peakDepth()).append('\n');
        sb.append("Estimated Memory: ").append(estimatedMemoryBytes()).append(" bytes\n");
        sb.append('\n');
        for (String event : eventLog) {
            sb.append(event).append('\n');
        }
        return sb.toString();
    }
}
