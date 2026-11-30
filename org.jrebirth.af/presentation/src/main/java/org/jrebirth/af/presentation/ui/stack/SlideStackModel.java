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
package org.jrebirth.af.presentation.ui.stack;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import javafx.animation.Animation;
import javafx.animation.ParallelTransition;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

import org.jrebirth.af.api.annotation.Link;
import org.jrebirth.af.api.ui.Model;
import org.jrebirth.af.api.wave.Wave;
import org.jrebirth.af.core.key.Key;
import org.jrebirth.af.core.ui.AbstractBaseModel;
import org.jrebirth.af.core.ui.DefaultModel;
import org.jrebirth.af.presentation.model.Presentation;
import org.jrebirth.af.presentation.model.Slide;
import org.jrebirth.af.presentation.service.PresentationService;
import org.jrebirth.af.presentation.ui.base.AbstractSlideModel.SlideFlow;
import org.jrebirth.af.presentation.ui.base.SlideModel;
import org.jrebirth.af.presentation.ui.base.SlideStep;
import org.jrebirth.af.presentation.ui.slidemenu.SlideMenuModel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The class <strong>SlideMenuModel</strong>.
 *
 * @author Sébastien Bordes
 *
 */
public final class SlideStackModel extends DefaultModel<SlideStackModel, SlideStackView> {

    /** The class logger. */
    private static final Logger LOGGER = LoggerFactory.getLogger(SlideStackModel.class);

    /** Node property flagging that the menu reset listener is already registered. */
    private static final String MENU_LISTENER_KEY = SlideStackModel.class.getName() + ".menuListener";

    /** The Current Slide Position. */
    private int slidePosition;

    /** The current slide selected. */
    private Slide selectedSlide;

    /** The current slide model selected. */
    private SlideModel<SlideStep> selectedSlideModel;

    /** Store a strong reference to the service to avoid reloading. */
    @Link
    private PresentationService presentationService;

    private final AtomicBoolean menuShown = new AtomicBoolean(false);

    private ParallelTransition slideAnimation;

    /** The slides of the presentation, resolved once. */
    private List<Slide> slides = Collections.emptyList();

    /** Slide model classes already resolved, keyed by class name. */
    private final Map<String, Class<Model>> modelClasses = new HashMap<>();

    /**
     * @return Returns the menuShown.
     */
    AtomicBoolean getMenuShown() {
        return this.menuShown;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void initModel() {
        // Load the Presentation content
        final Presentation presentation = getPresentationService().getPresentation();
        if (presentation != null && presentation.getSlides() != null) {
            this.slides = presentation.getSlides().getSlide();
        }
        if (!this.slides.isEmpty()) {
            this.slidePosition = 0;
            displaySlide(this.slides.get(this.slidePosition), false);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void initInnerComponents() {
        // Nothing to do yet
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void showView() {
        // Nothing to do generic
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void hideView() {
        // Nothing to do generic
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void processWave(final Wave wave) {
        // Nothing to do yet
    }

    /**
     * @return Returns the presentationService.
     */
    protected PresentationService getPresentationService() {
        return this.presentationService;
    }

    /**
     * Display a slide.
     *
     * @param slide the slide to display
     * @param isReverse indicate the direction (next or previous slide)
     */
    @SuppressWarnings("unchecked")
    private void displaySlide(final Slide slide, final boolean isReverse) {
        synchronized (this) {
            if (slide == null || slide == this.selectedSlide) {
                return;
            }
            try {

                LOGGER.trace("Display slide N°{} reverse={}", slide.getPage(), isReverse);

                final SlideModel<SlideStep> previousSlideModel = this.selectedSlideModel;

                this.selectedSlideModel = (SlideModel<SlideStep>) getModel(resolveModelClass(slide), slide);

                // Add the new slide to the stack
                if (!view().node().getChildren().contains(this.selectedSlideModel.node())) {
                    view().node().getChildren().add(this.selectedSlideModel.node());
                }

                // Play the animation
                this.slideAnimation = buildSlideTransition(isReverse, previousSlideModel, this.selectedSlideModel);

                this.selectedSlideModel.setCurrentFlow(isReverse ? SlideFlow.backward : SlideFlow.forward);

                if (isReverse) {

                    this.slideAnimation.setRate(-1);
                    this.slideAnimation.playFrom(this.slideAnimation.getCycleDuration());
                } else {
                    this.slideAnimation.setRate(1);
                    this.slideAnimation.playFromStart();
                }

                // Store the new default slide
                this.selectedSlide = slide;

            } catch (final ClassNotFoundException e) {
                LOGGER.error("Error while loading a slide", e);
            }
        }

    }

    /**
     * Resolve the model class of a slide, falling back to the presentation default model class.
     *
     * @param slide the slide to display
     *
     * @return the slide model class
     *
     * @throws ClassNotFoundException if the class cannot be loaded
     */
    @SuppressWarnings("unchecked")
    private Class<Model> resolveModelClass(final Slide slide) throws ClassNotFoundException {
        final String className = slide.getModelClass() == null
                ? getPresentationService().getPresentation().getSlides().getDefaultModelClass()
                : slide.getModelClass();
        if (className == null) {
            throw new ClassNotFoundException("No modelClass for slide " + slide.getPage() + " and no defaultModelClass");
        }
        Class<Model> modelClass = this.modelClasses.get(className);
        if (modelClass == null) {
            modelClass = (Class<Model>) Class.forName(className);
            this.modelClasses.put(className, modelClass);
        }
        return modelClass;
    }

    /**
     * Get the animation to use between slides.
     *
     * @param isReverse true for reverse mode
     * @param previousSlideModel the previous slide model
     * @param selectedSlideModel the current slide model
     *
     * @return the animation to show
     */
    private ParallelTransition buildSlideTransition(final boolean isReverse, final SlideModel<SlideStep> previousSlideModel, final SlideModel<SlideStep> selectedSlideModel) {
        final ParallelTransition slideAnimation = new ParallelTransition();

        if (previousSlideModel != null) {
            final Animation a = isReverse ? previousSlideModel.getShowAnimation() : previousSlideModel.getHideAnimation();
            if (a != null) {
                slideAnimation.getChildren().add(a);
            }
        }
        if (selectedSlideModel != null) {
            final Animation a = isReverse ? selectedSlideModel.getHideAnimation() : selectedSlideModel.getShowAnimation();
            if (a != null) {
                slideAnimation.getChildren().add(a);
            }
        }

        slideAnimation.setOnFinished(new javafx.event.EventHandler<ActionEvent>() {

            @Override
            public void handle(final ActionEvent arg0) {

                // FIX ME NOT APPROPRIATED !!!
                if (previousSlideModel instanceof AbstractBaseModel) {
                    ((AbstractBaseModel<?>) previousSlideModel).doHideView(null);
                }
                if (selectedSlideModel instanceof AbstractBaseModel) {
                    ((AbstractBaseModel<?>) selectedSlideModel).doShowView(null);
                }

                // Hide all other slides
                if (selectedSlideModel != null) {
                    final Node current = selectedSlideModel.node();
                    view().node().getChildren().removeIf(node -> node != current);
                }
            }
        });
        return slideAnimation;
    }

    /**
     * @return Returns the slidePosition.
     */
    public int getSlidePosition() {
        return this.slidePosition;
    }

    /**
     * @param slidePosition The slidePosition to set.
     */
    public void setSlidePosition(final int slidePosition) {
        this.slidePosition = slidePosition;
    }

    public boolean isReadyForSlideUpdate(final boolean isReverse) {
        synchronized (this) {
            if (this.slideAnimation != null && this.slideAnimation.getStatus() == Animation.Status.RUNNING) {

                this.slideAnimation.setRate(isReverse ? -4 : 4);

                return false;
            }
        }
        return true;
    }

    /**
     * @return Returns the slideAnimation.
     */
    public ParallelTransition getSlideAnimation() {
        return slideAnimation;
    }

    /**
     * Got to next slide.
     */
    public void next(final boolean skipSlideStep) {
        synchronized (this) {
            if (this.selectedSlideModel == null) {
                return;
            }
            // Try to display the next slide step first
            // If no slide step is remaining, display the next slide
            if ((skipSlideStep || this.selectedSlideModel.nextStep()) && this.slidePosition < this.slides.size() - 1) {
                this.slidePosition++;
                displaySlide(this.slides.get(this.slidePosition), false);
            }
        }
    }

    /**
     * Go to previous slide.
     */
    public void previous(final boolean skipSlideStep) {
        synchronized (this) {
            if (this.selectedSlideModel == null) {
                return;
            }
            // Try to display the previous slide step first
            // If no slide step is remaining, display the previous slide
            if ((skipSlideStep || this.selectedSlideModel.previousStep()) && this.slidePosition > 0) {
                this.slidePosition--;
                displaySlide(this.slides.get(this.slidePosition), !skipSlideStep);
            }
        }
    }

    /**
     * Go to the given slide.
     *
     * @param slide the slide to display, ignored if null or already displayed
     */
    public void gotoSlide(final Slide slide) {
        synchronized (this) {
            final int position = slide == null ? -1 : this.slides.indexOf(slide);
            if (position >= 0 && slide != this.selectedSlide) {
                this.slidePosition = position;
                displaySlide(slide, false);
            }
        }
    }

    /**
     * Display the slide menu to navigate.
     */
    public void showSlideMenu() {
        synchronized (this) {
            if (this.selectedSlide != null && !this.menuShown.getAndSet(true)) {
                final SlideMenuModel smm = getModel(Key.create(SlideMenuModel.class, this.selectedSlide));

                StackPane.setAlignment(smm.node(), Pos.CENTER);

                // Menu models are cached per slide, register the reset listener only once per menu node
                if (smm.node().getProperties().putIfAbsent(MENU_LISTENER_KEY, Boolean.TRUE) == null) {
                    smm.node().parentProperty().addListener((observable, oldValue, newValue) -> {
                        if (newValue == null) {
                            this.menuShown.set(false);
                        }
                    });
                }
                view().node().getChildren().add(smm.node());
            }
        }
    }
}
