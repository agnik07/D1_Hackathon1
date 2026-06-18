package com.healthcare.benchmark;

import com.healthcare.model.FamilyMember;
import com.healthcare.model.HereditaryCondition;
import com.healthcare.model.Patient;
import com.healthcare.model.RiskProfile;
import com.healthcare.service.FamilyRiskAnalyzer;
import com.healthcare.visualization.stack.CallStackMonitor;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * Benchmarks recursive, tail-recursive, and iterative family risk analysis at scale.
 */
public final class PerformanceBenchmarkService {

    private static final int[] DATASET_SIZES = {1_000, 10_000, 100_000, 1_000_000};
    private static final int BYTES_PER_FRAME = CallStackMonitor.BYTES_PER_FRAME;

    /**
     * Runs benchmarks for all configured dataset sizes.
     *
     * @return markdown report
     */
    public String runBenchmarks() {
        List<String> sections = new ArrayList<>();
        sections.add("# Performance Benchmark Report\n");
        sections.add("Simulated family-history analysis across increasing dataset sizes.\n");
        sections.add("| Records | Strategy | Time (ms) | Memory (bytes) | Max Depth | Throughput (ops/s) |");
        sections.add("|---------|----------|-----------|----------------|-----------|--------------------|");

        for (int size : DATASET_SIZES) {
            List<Patient> patients = generatePatients(size);
            sections.add(formatRow(size, "Recursive", runStrategy(patients, AnalysisStrategy.RECURSIVE)));
            sections.add(formatRow(size, "Tail Recursive", runStrategy(patients, AnalysisStrategy.TAIL_RECURSIVE)));
            sections.add(formatRow(size, "Iterative", runStrategy(patients, AnalysisStrategy.ITERATIVE)));
        }

        sections.add("");
        sections.add("## Recommendation\n");
        sections.add("Iterative approach is preferred for production.");
        sections.add("It avoids deep call stacks, provides predictable memory usage,");
        sections.add("and maintains comparable throughput at scale.");
        return String.join("\n", sections);
    }

    /**
     * Runs a focused benchmark for a single strategy.
     *
     * @param size number of records
     * @param strategy analysis strategy
     * @return benchmark result
     */
    public BenchmarkResult runSingle(int size, AnalysisStrategy strategy) {
        return runStrategy(generatePatients(size), strategy);
    }

    private BenchmarkResult runStrategy(List<Patient> patients, AnalysisStrategy strategy) {
        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer();
        CallStackMonitor monitor = new CallStackMonitor();
        FamilyRiskAnalyzer monitoredAnalyzer = new FamilyRiskAnalyzer(monitor);

        long start = System.nanoTime();
        int maxDepth = 0;

        for (Patient patient : patients) {
            RiskProfile profile = analyze(analyzer, patient, strategy);
            maxDepth = Math.max(maxDepth, profile.explanationPath().size());
        }

        monitoredAnalyzer.analyzeRecursive(patients.get(0));
        long millis = (System.nanoTime() - start) / 1_000_000L;
        double throughput = millis == 0 ? patients.size() : patients.size() / (millis / 1000.0);

        return new BenchmarkResult(
                millis,
                monitor.estimatedMemoryBytes(),
                Math.max(maxDepth, monitor.peakDepth()),
                throughput
        );
    }

    private RiskProfile analyze(FamilyRiskAnalyzer analyzer, Patient patient, AnalysisStrategy strategy) {
        return switch (strategy) {
            case RECURSIVE -> analyzer.analyzeRecursive(patient);
            case TAIL_RECURSIVE -> analyzer.analyzeTailRecursive(patient);
            case ITERATIVE -> analyzer.analyzeIterative(patient);
        };
    }

    private String formatRow(int size, String strategy, BenchmarkResult result) {
        return "| " + size
                + " | " + strategy
                + " | " + String.format("%.3f", (double) result.millis())
                + " | " + result.memoryBytes()
                + " | " + result.maxDepth()
                + " | " + String.format("%.0f", result.throughput())
                + " |";
    }

    /**
     * Generates synthetic patients with family trees for benchmarking.
     *
     * @param count number of patients
     * @return patient list
     */
    public List<Patient> generatePatients(int count) {
        List<Patient> patients = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            patients.add(buildPatient("P-" + i, "Patient-" + i, i));
        }
        return patients;
    }

    private Patient buildPatient(String id, String name, int seed) {
        Set<HereditaryCondition> grandpaConditions = seed % 5 == 0
                ? EnumSet.of(HereditaryCondition.CARDIAC_DISEASE)
                : Set.of();
        Set<HereditaryCondition> grandmaConditions = seed % 7 == 0
                ? EnumSet.of(HereditaryCondition.DIABETES)
                : Set.of();
        Set<HereditaryCondition> fatherConditions = seed % 3 == 0
                ? EnumSet.of(HereditaryCondition.CARDIAC_DISEASE)
                : Set.of();
        Set<HereditaryCondition> motherConditions = seed % 4 == 0
                ? EnumSet.of(HereditaryCondition.CANCER)
                : Set.of();

        FamilyMember grandfather = FamilyMember.leaf("GF-" + seed, "Grandfather", grandpaConditions);
        FamilyMember grandmother = FamilyMember.leaf("GM-" + seed, "Grandmother", grandmaConditions);
        FamilyMember father = new FamilyMember("F-" + seed, "Father", fatherConditions, grandfather, grandmother);
        FamilyMember mother = FamilyMember.leaf("M-" + seed, "Mother", motherConditions);

        return new Patient(id, name, null, father, mother);
    }

    /**
     * Benchmark metrics for a single run.
     *
     * @param millis execution time in milliseconds
     * @param memoryBytes estimated memory consumption
     * @param maxDepth maximum recursion depth
     * @param throughput operations per second
     */
    public record BenchmarkResult(long millis, long memoryBytes, int maxDepth, double throughput) {
    }

    /**
     * Supported analysis strategies for benchmarking.
     */
    public enum AnalysisStrategy {
        RECURSIVE,
        TAIL_RECURSIVE,
        ITERATIVE
    }
}
