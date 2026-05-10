package me.jules.lumen.compat;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChunkyCompat {
    private static final Logger LOGGER = LoggerFactory.getLogger("lumen-chunky");
    public static void init() {
        if (FabricLoader.getInstance().isModLoaded("chunky")) {
            LOGGER.info("Chunky detected! Integrating Lumen LOD generation with Chunky...");
        }
    }
}
