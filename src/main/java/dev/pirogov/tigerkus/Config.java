package dev.pirogov.tigerkus;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/**
 * The settings in use, and the file they are read from and saved to.
 * <p>
 * The settings in memory win: every save, at start and on each add or remove, replaces the whole file. An edit made
 * by hand survives only if it is loaded first, by /tigerkus reload or a restart.
 */
public class Config {
    private final Path file;
    public Settings settings = new Settings();

    /**
     * Reads the file and writes it back, which creates a missing file and adds missing keys to an existing one. A file
     * that cannot be read is left as it is.
     */
    public Config(Path file) {
        this.file = file;
        if (!Files.exists(file) || load()) {
            save();
        }
    }

    /**
     * Replaces the settings with those in the file. If the file cannot be read, logs why and keeps the settings in
     * use, which at start are the defaults.
     *
     * @return whether the file was loaded
     */
    public boolean load() {
        try {
            // Gson, which comes with the game, accepts the comments in the file.
            Settings loaded = new Gson().fromJson(Files.readString(file), Settings.class);
            if (loaded == null || loaded.avoiding == null || loaded.repulsion == null || loaded.uuids == null) {
                throw new JsonParseException("The file is empty, or avoiding, repulsion or uuids is null");
            }
            loaded.uuids = withoutInvalid(loaded.uuids);
            settings = loaded;
            return true;
        } catch (IOException | JsonParseException e) {
            TigerKus.LOGGER.error("Failed to load {}, the settings in use stay as they are", file, e);
            return false;
        }
    }

    /** If the file cannot be written, the settings in memory stay in use. */
    private void save() {
        try {
            Files.writeString(file, settings.toJson5());
        } catch (IOException e) {
            TigerKus.LOGGER.error("Failed to save {}", file, e);
        }
    }

    private static Set<String> withoutInvalid(Set<String> uuids) {
        Set<String> valid = new LinkedHashSet<>();
        for (String uuid : uuids) {
            try {
                // Gson reads a comma after the last entry as one more entry, null. As text it is an invalid UUID too.
                valid.add(UUID.fromString(String.valueOf(uuid)).toString());
            } catch (IllegalArgumentException e) {
                TigerKus.LOGGER.error("Invalid UUID: {}; {}", uuid, e.getMessage());
            }
        }
        return valid;
    }

    public boolean isTiger(UUID player) {
        return settings.uuids.contains(player.toString());
    }

    public void addTiger(UUID player) {
        settings.uuids.add(player.toString());
        save();
    }

    public void removeTiger(UUID player) {
        settings.uuids.remove(player.toString());
        save();
    }
}
