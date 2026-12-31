package dev.pirogov.tigerkus;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

/** The shared start of the mod. Each loader's entry point calls {@link #init} once, before any world exists. */
public class TigerKus {
    public static final String MOD_ID = "tigerkus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Config config;

    public static void init(Path configDirectory) {
        config = new Config(configDirectory.resolve("tigerkus.json5"));
        LOGGER.info("Initialized");
    }
}
