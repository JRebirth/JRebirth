package org.jrebirth.af.presentation.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import jakarta.xml.bind.JAXBException;
import javax.xml.stream.XMLStreamException;

import org.jrebirth.af.presentation.model.Presentation;
import org.jrebirth.af.presentation.model.Slide;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("PresentationService — safe presentation loading")
class PresentationServiceRegressionTest {

    @Test
    @DisplayName("Slides are loaded and numbered from 0")
    void loadAndNumberSlides() throws Exception {
        // Given
        try (InputStream in = getClass().getResourceAsStream("/TestPresentation.xml")) {
            // When
            final Presentation presentation = PresentationService.loadPresentation(in);
            // Then
            final List<Slide> slides = presentation.getSlides().getSlide();
            assertEquals(5, slides.size());
            for (int i = 0; i < slides.size(); i++) {
                assertEquals(i, slides.get(i).getPage());
            }
            assertEquals("org.jrebirth.af.presentation.ui.classic.ClassicModel", presentation.getSlides().getDefaultModelClass());
            assertEquals(3, slides.get(1).getContent().size());
        }
    }

    @Test
    @DisplayName("A presentation without slides element exposes an empty slide list")
    void missingSlidesElement() throws Exception {
        // Given
        final String xml = "<presentation xmlns=\"http://www.jrebirth.org/Presentation\"><title>T</title></presentation>";
        // When
        final Presentation presentation = PresentationService.loadPresentation(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        // Then
        assertNotNull(presentation.getSlides());
        assertTrue(presentation.getSlides().getSlide().isEmpty());
    }

    @Test
    @DisplayName("External entities are never resolved")
    void externalEntityNotResolved(@TempDir final Path tempDir) throws Exception {
        // Given
        final Path secret = tempDir.resolve("secret.txt");
        Files.writeString(secret, "leaked-secret");
        final String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                + "<!DOCTYPE presentation [<!ENTITY secret SYSTEM \"" + secret.toUri() + "\">]>"
                + "<presentation xmlns=\"http://www.jrebirth.org/Presentation\"><title>&secret;</title><slides/></presentation>";
        // When
        Presentation presentation = null;
        try {
            presentation = PresentationService.loadPresentation(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        } catch (final XMLStreamException | JAXBException expected) {
            // Rejecting the undeclared entity is a valid outcome
        }
        // Then
        if (presentation != null) {
            final String title = presentation.getTitle();
            assertFalse(title != null && title.contains("leaked-secret"), "External entity content must not be injected");
        }
    }
}
