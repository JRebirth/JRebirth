package org.jrebirth.af.presentation.ui.slidemenu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.jrebirth.af.presentation.model.Slide;
import org.jrebirth.af.presentation.model.SlideContent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("SlideMenuView — menu labels")
class SlideMenuViewRegressionTest {

    @Test
    @DisplayName("Escaped new lines are rendered on a single line")
    void escapedTitle() {
        // Given
        final Slide slide = new Slide();
        slide.setTitle("Splash\\nSlide");
        // When / Then
        assertEquals("Splash Slide", SlideMenuView.menuTitle(slide));
    }

    @Test
    @DisplayName("A slide without title uses its first content title, or nothing")
    void missingTitle() {
        // Given
        final Slide untitled = new Slide();
        final Slide withContent = new Slide();
        final SlideContent content = new SlideContent();
        content.setTitle("Content title");
        withContent.getContent().add(content);
        // When / Then
        assertEquals("", SlideMenuView.menuTitle(untitled));
        assertEquals("Content title", SlideMenuView.menuTitle(withContent));
    }
}
