/* * Copyright © Devin B. Royal. All Rights Reserved. | Status: Active Engineering */

package com.royal.api.engines;

import com.royal.api.core.BaseEngine;
import java.util.regex.Pattern;

/**
 * ContextCutterEngine: Reduces LLM overhead by stripping noise, 
 * HTML boilerplate, and redundant whitespace.
 */
public class ContextCutterEngine extends BaseEngine {

    private static final Pattern HTML_TAGS = Pattern.compile("<[^>]*>");
    private static final Pattern MULTI_SPACE = Pattern.compile("\\s+");

    public String optimize(String apiKey, String rawContent) {
        if (!isValidKey(apiKey)) return "UNAUTHORIZED";

        int initialLength = rawContent.length();

        // High-speed noise reduction
        String clean = HTML_TAGS.matcher(rawContent).replaceAll(" ");
        clean = MULTI_SPACE.matcher(clean).replaceAll(" ").trim();

        int savedChars = initialLength - clean.length();
        reportUsage(apiKey, "CHARS_SAVED", savedChars);

        return clean;
    }
}

/* * Copyright © Devin B. Royal. All Rights Reserved. | Status: Active Engineering */