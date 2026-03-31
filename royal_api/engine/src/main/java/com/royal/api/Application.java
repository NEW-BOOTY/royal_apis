/* * Copyright © 2025 Devin B. Royal. * All Rights Reserved. */
package com.royal.api;
import com.royal.api.engines.GhostLinkEngine;
import io.javalin.Javalin;

public class Application {
    public static void main(String[] args) {
        GhostLinkEngine ghost = new GhostLinkEngine();
        Javalin app = Javalin.create().start(8080);
        
        app.get("/health", ctx -> ctx.result("Royal Engine: ONLINE"));
        app.post("/ghost-link/trap", ctx -> {
            try {
                String key = ctx.header("X-API-Key");
                ctx.json(ghost.generateTrap(key));
            } catch (Exception e) { ctx.status(401).result(e.getMessage()); }
        });
    }
}
