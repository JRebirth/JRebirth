package org.jrebirth.af.core.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ClassUtility — safe reflection helpers")
class ClassUtilityRegressionTest {

    @Test
    @DisplayName("underscoreToCamelCase on an empty token does not throw")
    void underscoreToCamelCaseEmptyToken() {
        // Given / When
        final String result = ClassUtility.underscoreToCamelCase("");
        // Then
        assertEquals("", result);
    }

    @Test
    @DisplayName("findProperty matches field types using Field.getType()")
    void findPropertyByFieldType() {
        // Given
        final class Holder {
            public String title;
        }
        // When
        final var field = ClassUtility.findProperty(Holder.class, null, String.class);
        // Then
        assertNotNull(field, "String field must be discovered by type");
        assertEquals(String.class, field.getType());
    }
}