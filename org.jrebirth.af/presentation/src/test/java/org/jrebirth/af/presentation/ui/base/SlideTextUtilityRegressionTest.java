package org.jrebirth.af.presentation.ui.base;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("SlideTextUtility — XML text and link helpers")
class SlideTextUtilityRegressionTest {

    @Test
    @DisplayName("Escaped new lines and tabs become real characters")
    void unescape() {
        // Given
        final String raw = "Line 1\\nLine 2\\tTabbed";
        // When
        final String text = SlideTextUtility.unescape(raw);
        // Then
        assertEquals("Line 1\nLine 2\tTabbed", text);
        assertNull(SlideTextUtility.unescape(null));
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "www.jrebirth.org, http://www.jrebirth.org",
            "www.jrebirth.org:8080/doc, http://www.jrebirth.org:8080/doc",
            "https://www.jrebirth.org, https://www.jrebirth.org",
            "http://www.jrebirth.org, http://www.jrebirth.org",
    })
    @DisplayName("Links are prefixed by http:// only when they have no scheme")
    void toUrl(final String text, final String expected) {
        // When / Then
        assertEquals(expected, SlideTextUtility.toUrl(text));
    }
}
