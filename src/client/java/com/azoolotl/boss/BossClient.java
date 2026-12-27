package com.azoolotl.boss;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client-only entrypoint. Keep Minecraft client classes out of common/server code.
 */
public final class BossClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BossMod.LOGGER.info("Boss mod client initialized.");
    }
}
