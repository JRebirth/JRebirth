/**
 * Get more info at : www.jrebirth.org .
 * Copyright JRebirth.org © 2011-2013
 * Contact : sebastien.bordes@jrebirth.org
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jrebirth.af.presentation.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import org.jrebirth.af.core.service.DefaultService;
import org.jrebirth.af.presentation.model.Presentation;
import org.jrebirth.af.presentation.model.Slide;
import org.jrebirth.af.presentation.model.SlideList;
import org.jrebirth.af.presentation.resources.PrezParameters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The class <strong>PresentationService</strong>.
 *
 * @author Sébastien Bordes
 */
public final class PresentationService extends DefaultService {

    /** The class logger. */
    private static final Logger LOGGER = LoggerFactory.getLogger(PresentationService.class);

    /** The package of the JAXB generated model. */
    private static final String MODEL_PACKAGE = "org.jrebirth.af.presentation.model";

    /** The root configuration object. */
    private Presentation presentation;

    /**
     * {@inheritDoc}
     */
    @Override
    public void initService() {

        final String resourceName = PrezParameters.XML_FILE_LOCATION.get() + ".xml";

        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                LOGGER.error("Presentation file {} not found in classpath", resourceName);
            } else {
                this.presentation = loadPresentation(in);
            }
        } catch (final JAXBException | XMLStreamException | IOException | FactoryConfigurationError e) {
            LOGGER.error("Impossible to open {}", resourceName, e);
        }

        if (this.presentation == null) {
            // Let the slide stack display an empty presentation instead of failing on every access
            this.presentation = new Presentation();
            this.presentation.setSlides(new SlideList());
        }
    }

    /**
     * Read a presentation file and number its slides.
     *
     * DTD and external entities are disabled, presentation files never need them.
     *
     * @param in the XML content, not closed by this method
     *
     * @return the presentation
     *
     * @throws JAXBException if the content does not match the presentation schema
     * @throws XMLStreamException if the XML is malformed or references an entity declared by a DTD
     */
    public static Presentation loadPresentation(final InputStream in) throws JAXBException, XMLStreamException {

        final XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, Boolean.FALSE);
        factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, Boolean.FALSE);

        final XMLStreamReader xsr = factory.createXMLStreamReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        final Presentation presentation;
        try {
            presentation = Presentation.class.cast(JAXBElement.class.cast(JAXBContext.newInstance(MODEL_PACKAGE).createUnmarshaller().unmarshal(xsr)).getValue());
        } finally {
            xsr.close();
        }

        if (presentation.getSlides() == null) {
            presentation.setSlides(new SlideList());
        }
        int index = 0;
        for (final Slide slide : presentation.getSlides().getSlide()) {
            slide.setPage(index);
            index++;
        }
        return presentation;
    }

    /**
     * @return Returns the presentation.
     */
    public Presentation getPresentation() {
        return this.presentation;
    }
}
