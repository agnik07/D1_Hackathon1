package com.healthcare.util;

import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generates synthetic patient datasets for demos, dashboards, and benchmarks.
 */
public final class PatientDataGenerator {

    private static final Random RANDOM = new Random(42L);

    private PatientDataGenerator() {
    }

    /**
     * Generates patients with realistic vitals distributions (~85% stable).
     *
     * @param count number of patients to generate
     * @return generated patients with vitals
     */
    public static List<Patient> generatePatientsWithVitals(int count) {
        List<Patient> patients = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            String id = "P-" + String.format("%04d", i);
            String name = "Patient " + i;
            Vitals vitals = realisticVitals(i);
            patients.add(new Patient(id, name, vitals, null, null));
        }
        return patients;
    }

    /**
     * Creates the canonical demo patient (John Doe) with stable vitals.
     *
     * @return John Doe patient
     */
    public static Patient johnDoe() {
        Vitals vitals = new Vitals(
                Instant.now(),
                82,
                99,
                120,
                80,
                16,
                37.0
        );
        return new Patient("P-0001", "John Doe", vitals, null, null);
    }

    private static Vitals realisticVitals(int seed) {
        RANDOM.setSeed(seed);
        int bucket = seed % 100;

        if (bucket < 85) {
            return stableVitals();
        }
        if (bucket < 97) {
            return warningVitals();
        }
        return criticalVitals();
    }

    private static Vitals stableVitals() {
        return new Vitals(
                Instant.now(),
                65 + RANDOM.nextInt(30),
                95 + RANDOM.nextInt(5),
                110 + RANDOM.nextInt(20),
                70 + RANDOM.nextInt(10),
                14 + RANDOM.nextInt(6),
                36.5 + (RANDOM.nextDouble() * 0.8)
        );
    }

    private static Vitals warningVitals() {
        return new Vitals(
                Instant.now(),
                105 + RANDOM.nextInt(10),
                93 + RANDOM.nextInt(2),
                132 + RANDOM.nextInt(8),
                82 + RANDOM.nextInt(6),
                16 + RANDOM.nextInt(4),
                37.2 + (RANDOM.nextDouble() * 0.5)
        );
    }

    private static Vitals criticalVitals() {
        return new Vitals(
                Instant.now(),
                125 + RANDOM.nextInt(15),
                85 + RANDOM.nextInt(6),
                145 + RANDOM.nextInt(20),
                92 + RANDOM.nextInt(8),
                20 + RANDOM.nextInt(6),
                38.5 + (RANDOM.nextDouble() * 1.0)
        );
    }

    /**
     * Writes text content to the output directory.
     *
     * @param relativePath path relative to output/
     * @param content file content
     * @return absolute path written
     * @throws IOException if write fails
     */
    public static Path writeOutputFile(String relativePath, String content) throws IOException {
        Path outputDir = Path.of("output");
        Files.createDirectories(outputDir);
        Path target = outputDir.resolve(relativePath);
        if (target.getParent() != null) {
            Files.createDirectories(target.getParent());
        }
        Files.writeString(target, content, StandardCharsets.UTF_8);
        return target.toAbsolutePath();
    }
}
