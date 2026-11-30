package org.jrebirth.af.core.wave;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.jrebirth.af.api.wave.contract.WaveItem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("WaveBase — containsNotNull and relatedWave")
class WaveBaseRegressionTest {

    @Test
    @DisplayName("relatedWave(null) does not throw and leaves no related wave")
    void relatedWaveNullSafe() {
        // Given
        final WaveBase wave = (WaveBase) WBuilder.wave();
        wave.waveType(WBuilder.waveType("TEST"));
        // When
        wave.relatedWave(null);
        // Then
        assertNull(wave.relatedWave());
    }

    @Test
    @DisplayName("containsNotNull returns false when the wave item is absent")
    void containsNotNullMissingItem() {
        // Given
        final WaveBase wave = (WaveBase) WBuilder.wave();
        wave.waveType(WBuilder.waveType("TEST"));
        final WaveItem<String> item = new WaveItemBase<String>(false) { };
        // When / Then
        assertFalse(wave.containsNotNull(item), "missing item must not be considered non-null");
    }
}