package com.healthcare.repository;

import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for in-memory repositories.
 */
final class RepositoryTest {

    @Test
    void patientRepository_shouldSaveAndRetrieve() {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        Patient patient = new Patient("P-1", "Alice");
        repository.save(patient);

        assertTrue(repository.findById("P-1").isPresent());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void vitalsRepository_shouldSaveAndRetrieve() {
        InMemoryVitalsRepository repository = new InMemoryVitalsRepository();
        Vitals vitals = new Vitals(Instant.now(), 80, 98, 120, 80, 16, 37.0);
        repository.saveVitals("P-1", vitals);

        assertEquals(80, repository.getLatestVitals("P-1").heartRateBpm());
    }

    @Test
    void patientRepository_shouldBeThreadSafe() throws InterruptedException {
        InMemoryPatientRepository repository = new InMemoryPatientRepository();
        ExecutorService executor = Executors.newFixedThreadPool(8);
        CountDownLatch latch = new CountDownLatch(100);
        AtomicBoolean failed = new AtomicBoolean(false);

        for (int i = 0; i < 100; i++) {
            int index = i;
            executor.submit(() -> {
                try {
                    repository.save(new Patient("P-" + index, "Name-" + index));
                } catch (RuntimeException ex) {
                    failed.set(true);
                } finally {
                    latch.countDown();
                }
            });
        }

        assertTrue(latch.await(5, TimeUnit.SECONDS));
        executor.shutdown();
        assertEquals(false, failed.get());
        assertEquals(100, repository.findAll().size());
    }
}
