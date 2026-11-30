package org.jrebirth.af.presentation.ui.base;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;

import org.jrebirth.af.presentation.model.Slide;
import org.jrebirth.af.presentation.model.SlideContent;
import org.jrebirth.af.presentation.ui.classic.ClassicModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("AbstractSlideModel — step list and motion angle")
class AbstractSlideModelRegressionTest {

    @ParameterizedTest(name = "({0},{2}) -> ({1},{3}) = {4}°")
    @CsvSource({
            "0, 2000, 0, 0, 0",
            "-2000, 0, 0, 0, 0",
            "0, -2000, 0, 0, 180",
            "0, 0, 0, 1000, 90",
            "0, 0, -1000, 0, 90",
            "0, 0, 0, -1000, 270",
    })
    @DisplayName("Motion blur angle follows the move direction")
    void motionAngle(final double fromX, final double toX, final double fromY, final double toY, final double expected) {
        // When
        final double angle = AbstractSlideModel.findAngle(fromX, toX, fromY, toY);
        // Then
        assertEquals(expected, angle, 1e-9);
    }

    @Test
    @DisplayName("Step position is 0 before the slide is shown")
    void stepPositionBeforeShow() {
        // Given
        final ClassicModel model = new ClassicModel();
        // When / Then
        assertEquals(0, model.getStepPosition());
    }

    @Test
    @DisplayName("Unnamed contents and out of range indexes do not break the step list")
    void stepListWithUnnamedAndOutOfRangeContents() {
        // Given
        final Slide slide = new Slide();
        slide.getContent().add(new SlideContent());
        slide.getContent().add(new SlideContent());
        final SlideContent indexed = new SlideContent();
        indexed.setName("indexed");
        indexed.setIndex(BigInteger.valueOf(42));
        slide.getContent().add(indexed);

        final ClassicModel model = new ClassicModel();
        model.setSlide(slide);
        // When / Then
        assertDoesNotThrow(model::hasStep);
        assertTrue(model.hasStep());
    }
}
