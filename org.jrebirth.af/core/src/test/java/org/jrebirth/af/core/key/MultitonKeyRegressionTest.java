package org.jrebirth.af.core.key;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MultitonKey — equality and null key parts")
class MultitonKeyRegressionTest {

    @Test
    @DisplayName("equals is symmetric with another MultitonKey sharing the same parts")
    void equalsSymmetric() {
        // Given
        final MultitonKey<String> a = new MultitonKey<>(String.class, new Object[] { "one", "two" });
        final MultitonKey<String> b = new MultitonKey<>(String.class, new Object[] { "one", "two" });
        // When / Then
        assertEquals(a, b);
        assertEquals(b, a);
    }

    @Test
    @DisplayName("equals rejects arbitrary objects that only share toString()")
    void equalsRejectsNonMultiton() {
        // Given
        final MultitonKey<String> key = new MultitonKey<>(String.class, new Object[] { "x" });
        // When / Then
        assertFalse(key.equals(key.toString()));
    }

    @Test
    @DisplayName("null key parts are encoded safely instead of throwing during key build")
    void nullKeyPartEncoded() {
        // Given / When
        final MultitonKey<String> key = new MultitonKey<>(String.class, new Object[] { null });
        // Then
        assertTrue(key.key().contains("null"), "null parts must not break key generation");
    }

}