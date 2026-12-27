package com.azoolotl.boss;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main common/server entrypoint.
 * Replace or extend this starter class when adding your mod source.
 */
public final class BossMod implements ModInitializer {
    public static final String MOD_ID = "boss";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Boss mod initialized.");
    }
}
