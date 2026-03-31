/* * Copyright © 2025 Devin B. Royal. * All Rights Reserved. */
package com.royal.api.engines;
import com.royal.api.core.BaseEngine;
import java.util.Map;
import java.util.UUID;

public class GhostLinkEngine extends BaseEngine {
    public Map<String, String> generateTrap(String apiKey) {
        if (!isValidKey(apiKey)) throw new SecurityException("Unauthorized");
        String tid = UUID.randomUUID().toString();
        reportUsage(apiKey, "GHOST_LINK_TRAP", 1);
        return Map.of("snippet", "<a href='/verify/"+tid+"' style='display:none;'>Check</a>", "trap_id", tid);
    }
}
