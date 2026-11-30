package org.jrebirth.af.core.concurrent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;

import org.jrebirth.af.api.concurrent.JRebirthRunnable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("SyncRunnable — synchronous execution contract")
class SyncRunnableRegressionTest {

    @Test
    @DisplayName("creationTime stays stable for queue ordering comparisons")
    void creationTimeStable() {
        // Given
        final SyncRunnable runnable = new SyncRunnable((JRebirthRunnable) () -> { });
        final Instant first = runnable.creationTime();
        // When
        final Instant second = runnable.creationTime();
        // Then
        assertEquals(first, second, "creation time must be frozen at construction");
    }

    @Test
    @DisplayName("waitEnd returns after a failing task because hasRun is set in finally")
    void waitEndAfterFailure() {
        // Given
        final AtomicBoolean ran = new AtomicBoolean();
        final SyncRunnable runnable = new SyncRunnable((JRebirthRunnable) () -> {
            ran.set(true);
            throw new RuntimeException("boom");
        });
        // When
        runnable.run();
        runnable.waitEnd(500);
        // Then
        assertTrue(ran.get(), "inner runnable must have been invoked");
    }
}