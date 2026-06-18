package com.healthcare.benchmark;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for performance benchmarking.
 */
final class PerformanceBenchmarkServiceTest {

    @Test
    void runSingle_shouldCompleteForAllStrategies() {
        PerformanceBenchmarkService service = new PerformanceBenchmarkService();

        for (PerformanceBenchmarkService.AnalysisStrategy strategy :
                PerformanceBenchmarkService.AnalysisStrategy.values()) {
            PerformanceBenchmarkService.BenchmarkResult result = service.runSingle(100, strategy);
            assertTrue(result.millis() >= 0);
            assertTrue(result.throughput() >= 0);
        }
    }

    @Test
    void runBenchmarks_shouldGenerateMarkdownReport() {
        PerformanceBenchmarkService service = new PerformanceBenchmarkService();
        String report = service.runBenchmarks();

        assertTrue(report.contains("Performance Benchmark Report"));
        assertTrue(report.contains("Iterative approach is preferred for production"));
    }
}
