package com.veloblur.client;

import net.fabricmc.api.ClientModInitializer;

/**
 * VeloBlur client entrypoint.
 *
 * Keep the first milestone intentionally small: confirm the project loads
 * before adding version-sensitive rendering hooks.
 */
public final class VeloBlurClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[VeloBlur] Client initialized.");
    }
}
