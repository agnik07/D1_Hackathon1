package com.healthcare.visualization.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for call stack monitoring.
 */
final class CallStackMonitorTest {

    @Test
    void monitor_shouldTrackPushPopAndMemory() {
        CallStackMonitor monitor = new CallStackMonitor();
        monitor.push("analyze", "Father");
        monitor.push("analyze", "Grandfather");
        monitor.pop("analyze", "Grandfather");
        monitor.pop("analyze", "Father");

        assertEquals(0, monitor.currentDepth());
        assertEquals(2, monitor.peakDepth());
        assertEquals(2L * CallStackMonitor.BYTES_PER_FRAME, monitor.estimatedMemoryBytes());
        assertTrue(monitor.renderLog().contains("PUSH"));
        assertTrue(monitor.renderLog().contains("POP"));
    }
}
