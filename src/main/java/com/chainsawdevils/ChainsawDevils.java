package com.chainsawdevils;

import net.fabricmc.api.ModInitializer;

public class ChainsawDevils implements ModInitializer {
    public static final String MOD_ID = "chainsawdevils";

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
    }
}
