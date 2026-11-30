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
package org.jrebirth.af.presentation.ui.qanda;

import java.util.List;

import org.jrebirth.af.presentation.model.SlideContent;
import org.jrebirth.af.presentation.ui.base.AbstractSlideModel;
import org.jrebirth.af.presentation.ui.base.SlideStep;
import org.jrebirth.af.presentation.ui.base.SlideTextUtility;

/**
 * The class <strong>QandAModel</strong>.
 *
 * @author Sébastien Bordes
 */
public class QandAModel extends AbstractSlideModel<QandAModel, QandAView, SlideStep> {

    // public enum QandAStep implements SlideStep {
    // question, answer
    // };

    private SlideContent currentSlideContent;

    /** The position of the current content into the slide content list. */
    private int currentContentIndex = -1;

    /**
     * {@inheritDoc}
     */
    @Override
    protected SlideStep[] initializeSlideStep() {
        return new SlideStep[0];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void showView() {
        super.showView();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void hideView() {
        super.hideView();
        // Reset
        this.currentSlideContent = null;
        this.currentContentIndex = -1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void showSlideStep(final SlideStep slideStep) {
        // switch (slideStep) {
        // case question:
        // getView().showNext();
        // break;
        // case answer:
        // getView().showAnswer();
        // break;
        // default:
        // break;
        // }

        final List<SlideContent> contents = getSlide().getContent();
        if (contents.isEmpty()) {
            return;
        }

        final String currentTitle = this.currentSlideContent != null ? formatString(this.currentSlideContent.getTitle()) : null;
        final int idx = this.currentSlideContent != null ? this.currentContentIndex : isForwardFlow() ? -1 : contents.size();

        if (isForwardFlow()) {
            this.currentContentIndex = nextContentIndex(idx, contents.size());
            this.currentSlideContent = contents.get(this.currentContentIndex);
            view().showNext(currentTitle, formatString(this.currentSlideContent.getTitle()));
        } else {
            this.currentContentIndex = previousContentIndex(idx, contents.size());
            this.currentSlideContent = contents.get(this.currentContentIndex);
            view().showPrevious(currentTitle, formatString(this.currentSlideContent.getTitle()));
        }
    }

    /**
     * Compute the index of the content displayed after the current one.
     *
     * @param currentIndex the current content index, -1 if none
     * @param size the number of contents
     *
     * @return the next content index, bounded to the last content
     */
    static int nextContentIndex(final int currentIndex, final int size) {
        return Math.min(currentIndex + 1, size - 1);
    }

    /**
     * Compute the index of the content displayed before the current one.
     *
     * @param currentIndex the current content index, size if none
     * @param size the number of contents
     *
     * @return the previous content index, the last one when going back from the first
     */
    static int previousContentIndex(final int currentIndex, final int size) {
        return currentIndex <= 0 || currentIndex > size ? size - 1 : currentIndex - 1;
    }

    // public boolean checkContent() {
    // boolean res = true;
    //
    // res &= !getSlide().getContent().isEmpty();
    //
    // res &= getSlide().getContent().get(0).getItem().size() >= 2;
    //
    // return res;
    // }

    // /**
    // * Return the question text.
    // *
    // * @return the question
    // */
    // public String getQuestion() {
    // return getSlide().getContent().get(0).getItem().get(0).getValue().replaceAll("\\\\n", "\n");
    // }
    //
    // /**
    // * Return the answer text.
    // *
    // * @return the answer
    // */
    // public String getAnswer() {
    // return getSlide().getContent().get(0).getItem().get(1).getValue().replaceAll("\\\\n", "\n");
    // }

    public String formatString(final String source) {
        return source != null ? SlideTextUtility.unescape(source) : "";
    }

    /**
     * Return the style class.
     *
     * @return the style class
     */
    public String getStyleClass() {
        return getSlide().getStyle();
    }

}
