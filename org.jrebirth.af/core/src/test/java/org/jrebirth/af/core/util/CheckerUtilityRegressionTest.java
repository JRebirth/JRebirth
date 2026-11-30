package org.jrebirth.af.core.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

import org.jrebirth.af.api.wave.Wave;
import org.jrebirth.af.api.wave.contract.WaveItem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CheckerUtility — wave handler signature checks")
class CheckerUtilityRegressionTest {

    @Test
    @DisplayName("checkMethodSignature does not throw when the method has no parameters and wave items are empty")
    void noParamsNoWaveItems() throws NoSuchMethodException {
        // Given
        final Method waveOnly = NoWaveHandler.class.getDeclaredMethod("handle", Wave.class);
        final List<WaveItem<?>> emptyItems = Collections.emptyList();
        // When
        final boolean ok = CheckerUtility.checkMethodSignature(waveOnly, emptyItems);
        // Then
        assertTrue(ok, "single Wave parameter with empty wave items must match");
    }

    private static final class NoWaveHandler {
        void handle() {
            // no-op
        }

        void handle(Wave wave) {
            // compliant single-arg
        }
    }
}