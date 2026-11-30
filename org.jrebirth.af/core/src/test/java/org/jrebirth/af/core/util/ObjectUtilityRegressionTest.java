package org.jrebirth.af.core.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ObjectUtility — string helpers")
class ObjectUtilityRegressionTest {

    @Test
    @DisplayName("lowerFirstChar on an empty string returns empty without throwing")
    void lowerFirstCharEmpty() {
        // Given / When
        final String result = ObjectUtility.lowerFirstChar("");
        // Then
        assertEquals("", result);
    }
}