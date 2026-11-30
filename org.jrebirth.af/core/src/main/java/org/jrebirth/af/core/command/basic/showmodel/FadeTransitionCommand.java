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
package org.jrebirth.af.core.command.basic.showmodel;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.util.Duration;

import org.jrebirth.af.api.concurrent.RunInto;
import org.jrebirth.af.api.concurrent.RunType;
import org.jrebirth.af.api.exception.CoreRuntimeException;
import org.jrebirth.af.api.wave.Wave;
import org.jrebirth.af.core.command.single.AbstractSingleCommand;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Class FadeTransitionCommand.
 *
 * Add a fading transition to switch 2 model node hold into a stackpane (or equivalent).
 */
@RunInto(RunType.JAT)
public class FadeTransitionCommand extends AbstractSingleCommand<DisplayModelWaveBean> {

    /** The Constant LOGGER. */
    private static final Logger LOGGER = LoggerFactory.getLogger(FadeTransitionCommand.class);

    /**
     * {@inheritDoc}
     */
    @Override
    protected void initCommand() {
        // Nothing to do yet
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void perform(final Wave wave) {

        final DisplayModelWaveBean displayBean = waveBean(wave);
        if (displayBean == null) {
            throw new CoreRuntimeException("FadeTransitionCommand requires a DisplayModelWaveBean");
        }

        // The old node is the one that exists into the parent container (or null if none)
        Node oldNode = displayBean.hideModel() == null ? null : displayBean.hideModel().node();

        if (oldNode == null) {
            final ObservableList<Node> parentContainer = displayBean.childrenPlaceHolder();
            if (parentContainer == null) {
                throw new CoreRuntimeException("FadeTransitionCommand requires childrenPlaceHolder or hideModel");
            }
            oldNode = parentContainer.size() > 1 ? parentContainer.get(parentContainer.size() - 1) : null;
        }

        // The new node is the one create by PrepareModelCommand
        final Node newNode = waveBean(wave).showModel() == null ? null : waveBean(wave).showModel().node();

        if (oldNode != null || newNode != null) {
            final ParallelTransition animation = new ParallelTransition();

            if (oldNode != null) {
                final FadeTransition ft = new FadeTransition();
                ft.setDuration(Duration.millis(600));
                ft.setNode(oldNode);
                ft.setFromValue(1.0);
                ft.setToValue(0.0);

                animation.getChildren().add(ft);
            }
            if (newNode != null) {

                final FadeTransition ft = new FadeTransition();
                ft.setDuration(Duration.millis(600));
                ft.setNode(newNode);
                ft.setFromValue(0.0);
                ft.setToValue(1.0);

                animation.getChildren().add(ft);
            }

            final Node oldNodeLink = oldNode;

            // When animation is finished remove the hidden node from the stack to let only one node at the same time
            animation.setOnFinished(event -> {
                if (oldNodeLink != null) {
                    // remove the old nod from the stack to hide it
                    waveBean(wave).childrenPlaceHolder().remove(oldNodeLink);

                    LOGGER.info("Remove " + oldNodeLink.toString() + " from stack container");
                }
                // FIXME do it in the right way
                waveBean(wave).showModel().doShowView(wave);
            });
            animation.playFromStart();
        }

    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void initInnerComponents() {
        // Nothing to do
    }

}
