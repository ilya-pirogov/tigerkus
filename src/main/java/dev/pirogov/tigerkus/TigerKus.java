package dev.pirogov.tigerkus;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

/**
 * The shared start of the mod. Each loader's entry point calls {@link #init} once, before any world exists.
 * <p>
 * Everything else is called by the game itself, through the classes in the {@code mixin} package. A mixin is merged
 * into a class of the game when that class is loaded, and so adds code to the game's own methods. The loaders offer
 * events for the same purpose, but each loader has its own; a mixin is the same code for all of them.
 * {@code tigerkus.mixins.json} lists the mixins: one that is missing there does nothing.
 */
public class TigerKus {
    public static final String MOD_ID = "tigerkus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Config config;

    public static void init(Path configDirectory) {
        config = new Config(configDirectory.resolve("tigerkus.json5"));
        LOGGER.info("Initialized");
    }
}
