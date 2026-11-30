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
package org.jrebirth.af.presentation.ui.base;

import java.util.regex.Pattern;

/**
 * The class <strong>SlideTextUtility</strong>.
 *
 * Text helpers shared by slide models and views.
 *
 * @author Sébastien Bordes
 */
public final class SlideTextUtility {

    /** Matches an URL that already starts with a scheme (http://, https://, ftp://...). */
    private static final Pattern URL_SCHEME = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+.-]*://.*");

    /**
     * Private constructor.
     */
    private SlideTextUtility() {
        // Utility class
    }

    /**
     * Convert the escaped sequences written into presentation XML files (\n and \t) into real characters.
     *
     * @param source the raw text, may be null
     *
     * @return the unescaped text or null if source is null
     */
    public static String unescape(final String source) {
        if (source == null || source.indexOf('\\') < 0) {
            return source;
        }
        return source.replace("\\n", "\n").replace("\\t", "\t");
    }

    /**
     * Build the URL copied when a slide link is activated.
     *
     * @param text the link text
     *
     * @return the text itself if it already has a scheme, otherwise the text prefixed by http://
     */
    public static String toUrl(final String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return URL_SCHEME.matcher(text).matches() ? text : "http://" + text;
    }
}
