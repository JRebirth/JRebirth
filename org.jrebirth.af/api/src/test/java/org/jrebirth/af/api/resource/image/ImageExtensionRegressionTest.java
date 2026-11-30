package org.jrebirth.af.api.resource.image;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * Before the fix, {@code of(".png")} returned NONE and JPEG did not round-trip.
 * After the fix, {@code of(x.toString())} equals {@code x} for every extension.
 */
@DisplayName("ImageExtension — extension strings round-trip")
class ImageExtensionRegressionTest {

    @ParameterizedTest
    @EnumSource(ImageExtension.class)
    @DisplayName("of(toString()) returns the same enum constant for every ImageExtension")
    void roundTripFromToString(ImageExtension ext) {
        // Given
        final String asPath = ext.toString();
        // When
        final ImageExtension parsed = ImageExtension.of(asPath);
        // Then
        assertEquals(ext, parsed, "of(" + asPath + ") must round-trip");
    }

    @ParameterizedTest
    @org.junit.jupiter.params.provider.CsvSource({ "jpeg, JPG", ".JPEG, JPG", "PNG, PNG", ", NONE" })
    @DisplayName("Normalized file extensions map to the expected enum")
    void parsesCommonFileExtensions(String input, ImageExtension expected) {
        // When
        final ImageExtension parsed = ImageExtension.of(input);
        // Then
        assertEquals(expected, parsed, "input " + input);
    }
}