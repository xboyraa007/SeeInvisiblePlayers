package com.seeinvisible;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeeInvisibleMod implements ModInitializer {
    public static final String MOD_ID = "seeinvisible";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("See Invisible Mod initialized for Fabric 1.21.11");
    }
}
