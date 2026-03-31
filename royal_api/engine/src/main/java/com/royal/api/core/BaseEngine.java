/* * Copyright © 2025 Devin B. Royal. * All Rights Reserved. */
package com.royal.api.core;
import java.util.UUID;
public abstract class BaseEngine {
    protected void reportUsage(String apiKey, String feature, int count) {
        System.out.printf("[BILLING] Key: %s | Feature: %s | Units: %d%n", apiKey, feature, count);
    }
    protected boolean isValidKey(String apiKey) { return apiKey != null && apiKey.startsWith("sk_royal_"); }
}
