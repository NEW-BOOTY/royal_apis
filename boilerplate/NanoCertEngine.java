/* * Copyright © Devin B. Royal. All Rights Reserved. | Status: Active Engineering */

package com.royal.api.engines;

import com.royal.api.core.BaseEngine;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * NanoCertEngine: Provides a tamper-evident digital seal for 
 * actions using HMAC SHA-256 signatures.
 */
public class NanoCertEngine extends BaseEngine {

    private static final String ALGORITHM = "HmacSHA256";
    private final String masterSecret;

    public NanoCertEngine(String masterSecret) {
        this.masterSecret = masterSecret;
    }

    public String generateSeal(String apiKey, String data) throws Exception {
        if (!isValidKey(apiKey)) throw new SecurityException("Auth Failure");

        Mac hmac = Mac.getInstance(ALGORITHM);
        SecretKeySpec keySpec = new SecretKeySpec(masterSecret.getBytes(), ALGORITHM);
        hmac.init(keySpec);

        byte[] rawHmac = hmac.doFinal(data.getBytes());
        String seal = Base64.getEncoder().encodeToString(rawHmac);

        reportUsage(apiKey, "SEAL_ISSUED", 1);
        return seal;
    }
}

/* * Copyright © Devin B. Royal. All Rights Reserved. | Status: Active Engineering */