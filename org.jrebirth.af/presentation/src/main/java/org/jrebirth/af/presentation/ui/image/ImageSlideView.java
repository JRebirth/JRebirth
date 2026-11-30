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
package org.jrebirth.af.presentation.ui.image;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import org.jrebirth.af.api.exception.CoreException;
import org.jrebirth.af.core.resource.Resources;
import org.jrebirth.af.core.resource.image.RelImage;
import org.jrebirth.af.presentation.model.AnimationType;
import org.jrebirth.af.presentation.ui.base.AbstractSlideView;

/**
 *
 * The class <strong>ImageSlideView</strong>.
 *
 * @author Sébastien Bordes
 *
 */
public final class ImageSlideView extends
        AbstractSlideView<ImageSlideModel, StackPane, ImageSlideController> {

    /**
     * The <code>RANDOM</code> field is used to build a random integer.
     */
    private static final Random RANDOM = new Random();

    /** The tile transition, only built for tiled show animations. */
    private Animation tileTransition;

    /** The pane holding image tiles while the tile transition runs. */
    private Pane tilePane;

    /** The image node displayed when no tile is displayed. */
    private ImageView imageView;

    /** The fade transition. */
    private Animation fadeTransition;

    /** The image to display. */
    private Image image;

    /** The number of tiles per row and column. */
    private int tilePerRow = 50;

    private Label slideLabel;

    /**
     * Default Constructor.
     *
     * @param model the splash view model
     *
     * @throws CoreException if build fails
     */
    public ImageSlideView(final ImageSlideModel model) throws CoreException {
        super(model);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void initView() {

        node().getStyleClass().add("ImageSlide");
        if (model().getSlide().getStyle() != null) {
            node().getStyleClass().add(model().getSlide().getStyle());
        }

        final String imageName = model().getImage();
        this.image = imageName == null ? null : Resources.create(new RelImage(imageName)).module(getClass().getModule()).get();

        if (this.image != null) {
            this.imageView = new ImageView();
            this.imageView.setImage(this.image);
            this.imageView.setFitWidth(this.image.getWidth());
            this.imageView.setFitHeight(this.image.getHeight());

            if (isTiled()) {
                this.tilePerRow = AnimationType.TILE_IN == model().getSlide().getShowAnimation() ? 5 : 50;
                // Tiles replace the image node until the tile transition is finished
                getTileTransition();
            } else {
                node().getChildren().add(this.imageView);
            }
        }

        if (model().getTitle() != null) {
            this.slideLabel = new Label();
            this.slideLabel.setPrefSize(1200, 80);
            this.slideLabel.setAlignment(Pos.CENTER);
            this.slideLabel.getStyleClass().add("ImageTitle");
            this.slideLabel.setText(model().getTitle());
            node().getChildren().add(this.slideLabel);
            this.slideLabel.setOpacity(0.0);

            StackPane.setAlignment(this.slideLabel, Pos.BOTTOM_CENTER);
            StackPane.setMargin(this.slideLabel, new Insets(0, 0, 100, 0));
        }

    }

    /**
     * Check if the slide is shown with a tile animation.
     *
     * @return true for TileIn and TileIn60k show animations
     */
    private boolean isTiled() {
        final AnimationType showAnimation = model().getSlide().getShowAnimation();
        return AnimationType.TILE_IN == showAnimation || AnimationType.TILE_IN_60_K == showAnimation;
    }

    /**
     * Return the image node.
     *
     * @return the image node
     */
    Image getImage() {
        return this.image;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {

        if (this.tileTransition != null) {
            final ParallelTransition st = new ParallelTransition();
            st.getChildren().add(this.tileTransition);
            if (this.slideLabel != null) {
                st.getChildren().add(getSlideLabelTransition(Duration.millis(1200)));
            }
            st.play();
        } else if (this.slideLabel != null) {
            getSlideLabelTransition(Duration.millis(0)).play();
        }
    }

    /**
     * Build the fade transition of the slide title.
     *
     * @param gap the delay before the title is faded in
     *
     * @return the title fade transition
     */
    private FadeTransition getSlideLabelTransition(final Duration gap) {
        FadeTransition fadeTransition = new FadeTransition();
        fadeTransition.setNode(this.slideLabel);
        fadeTransition.setDelay(gap);
        fadeTransition.setDuration(Duration.millis(1200));
        fadeTransition.setFromValue(0);
        fadeTransition.setToValue(1);
        return fadeTransition;
    }

    /**
     * @return Returns the fadeTransition.
     */
    Animation getFadeTransition() {
        if (this.fadeTransition == null) {
            this.fadeTransition = new FadeTransition();
            ((FadeTransition) this.fadeTransition).setNode(node());
            ((FadeTransition) this.fadeTransition).setFromValue(0);
            ((FadeTransition) this.fadeTransition).setToValue(1);
            ((FadeTransition) this.fadeTransition).setDuration(Duration.seconds(1));
        }
        return this.fadeTransition;
    }

    /**
     * Build the tile transition, the tiles are added to the slide and replaced by a single image node once the transition is finished.
     *
     * @return Returns the tileTransition, null if there is no image to display
     */
    Animation getTileTransition() {
        if (this.tileTransition == null && this.image != null) {

            final double width = this.image.getWidth();
            final double height = this.image.getHeight();
            final double tileWidth = width / this.tilePerRow;
            final double tileHeight = height / this.tilePerRow;

            this.tilePane = new Pane();
            this.tilePane.setMinSize(width, height);
            this.tilePane.setPrefSize(width, height);
            this.tilePane.setMaxSize(width, height);

            final List<Animation> fades = new ArrayList<>(this.tilePerRow * this.tilePerRow);

            for (int column = 0; column < this.tilePerRow; column++) {
                for (int row = 0; row < this.tilePerRow; row++) {

                    final double x = column * tileWidth;
                    final double y = row * tileHeight;

                    final ImageView iv = new ImageView(this.image);
                    iv.setViewport(new Rectangle2D(x, y, tileWidth, tileHeight));
                    iv.setOpacity(0.0);
                    iv.relocate(x, y);
                    this.tilePane.getChildren().add(iv);

                    final PauseTransition pauseTransition = new PauseTransition(getRandomDuration());
                    final FadeTransition fadeTransition = new FadeTransition(getRandomDuration());
                    fadeTransition.setFromValue(0.0);
                    fadeTransition.setToValue(1.0);
                    fades.add(new SequentialTransition(iv, pauseTransition, fadeTransition));
                }
            }
            node().getChildren().add(0, this.tilePane);

            this.tileTransition = new ParallelTransition();
            ((ParallelTransition) this.tileTransition).getChildren().setAll(fades);

            this.tileTransition.setOnFinished(new EventHandler<ActionEvent>() {

                @Override
                public void handle(final ActionEvent arg0) {
                    // Swap the tiles for a single node to render
                    final int index = node().getChildren().indexOf(ImageSlideView.this.tilePane);
                    if (index >= 0) {
                        node().getChildren().set(index, ImageSlideView.this.imageView);
                    }
                    ImageSlideView.this.tilePane = null;
                    ImageSlideView.this.tileTransition = null;
                    for (final Node n : node().getChildren()) {
                        n.setOpacity(1.0);
                    }
                }
            });
        }
        return this.tileTransition;
    }

    /**
     * Get a random duration from the range [300-1200].
     *
     * @return a duration object
     */
    private Duration getRandomDuration() {
        return Duration.millis(RANDOM.nextInt(Integer.MAX_VALUE) % 900 + 300);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reload() {
        // Nothing to do yet
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void hide() {
        // Nothing to do yet
    }

}
