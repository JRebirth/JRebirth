package org.jrebirth.af.presentation.ui.qanda;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("QandAModel — content navigation without index attribute")
class QandAModelRegressionTest {

    @Test
    @DisplayName("Forward navigation starts at the first content and stops at the last one")
    void forward() {
        // Given
        final int size = 3;
        // When / Then
        assertEquals(0, QandAModel.nextContentIndex(-1, size));
        assertEquals(1, QandAModel.nextContentIndex(0, size));
        assertEquals(2, QandAModel.nextContentIndex(2, size));
    }

    @Test
    @DisplayName("Backward navigation starts at the last content")
    void backward() {
        // Given
        final int size = 3;
        // When / Then
        assertEquals(2, QandAModel.previousContentIndex(size, size));
        assertEquals(1, QandAModel.previousContentIndex(2, size));
        assertEquals(0, QandAModel.previousContentIndex(1, size));
    }
}
