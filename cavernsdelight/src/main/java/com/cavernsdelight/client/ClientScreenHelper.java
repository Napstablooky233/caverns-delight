package com.cavernsdelight.client;

import net.minecraft.client.Minecraft;

/**
 * Client-only screen helpers.
 * <p>
 * This class must never be referenced from common code paths that run on a dedicated server; use
 * {@code DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ...)} (or a similar dist-safe guard) instead of
 * touching it directly.
 */
public final class ClientScreenHelper {
    private ClientScreenHelper() {
    }

    /**
     * Opens the Cavern's Delight guidebook screen.
     * <p>
     * Client only.
     */
    public static void openGuideScreen() {
        Minecraft.getInstance().setScreen(new CavernGuideScreen());
    }
}
