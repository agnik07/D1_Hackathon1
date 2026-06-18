package com.healthcare.benchmark;

import com.healthcare.util.PatientDataGenerator;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Extended benchmark service tests.
 */
final class PerformanceBenchmarkServiceExtendedTest {

    @Test
    void generatePatients_shouldCreateFamilyTrees() {
        PerformanceBenchmarkService service = new PerformanceBenchmarkService();
        assertEquals(50, service.generatePatients(50).size());
    }

    @Test
    void writeOutputFile_shouldPersistBenchmarkReport() throws Exception {
        PerformanceBenchmarkService service = new PerformanceBenchmarkService();
        String report = service.runBenchmarks();
        Path path = PatientDataGenerator.writeOutputFile("test-benchmark.md", report);

        assertTrue(Files.exists(path));
        assertTrue(Files.readString(path).contains("Recursive"));
        Files.deleteIfExists(path);
    }
}
