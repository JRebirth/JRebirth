package org.jrebirth.af.core.ui.fxml;

import org.jrebirth.af.api.exception.CoreRuntimeException;
import org.jrebirth.af.api.log.JRLogger;
import org.jrebirth.af.api.ui.Model;
import org.jrebirth.af.api.ui.View;
import org.jrebirth.af.api.ui.fxml.FXMLController;
import org.jrebirth.af.core.log.JRLoggerFactory;

/**
 * The class <strong>DefaultFXMLControllerFactory</strong>.
 *
 * @author Sébastien Bordes
 */
public class DefaultFXMLControllerFactory extends AbstractFXMLControllerFactory {

    /** The class logger. */
    private static final JRLogger LOGGER = JRLoggerFactory.getLogger(DefaultFXMLControllerFactory.class);

    /**
     * {@inheritDoc}
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object call(final Class<?> controllerClass) {
        try {
            final FXMLController<Model, View<Model, ?, ?>> controller =
                    (FXMLController<Model, View<Model, ?, ?>>) controllerClass.getDeclaredConstructor().newInstance();
            controller.model(relatedModel());
            return controller;
        } catch (ReflectiveOperationException e) {
            LOGGER.log(FXMLMessages.DEFAULT_CTRLR_CREATION_ERROR, e, e.getMessage());
            throw new CoreRuntimeException("Cannot instantiate FXML controller " + controllerClass.getName(), e);
        }
    }
}
