package com.boryafix;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BoryaFix implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("borya-fix");

    @Override
    public void onInitialize() {
        LOGGER.info("Borya Fix loaded!");
    }
}
