package dev.pirogov.tigerkus;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/** The settings in use, and the file they are read from and saved to. */
public class Config {
    private final Path file;
    public Settings settings = new Settings();

    /** Reads the file and writes it back, which creates a missing file and adds missing keys to an existing one. */
    public Config(Path file) {
        this.file = file;
        try {
            if (Files.exists(file)) {
                load();
            }
            save();
        } catch (RuntimeException e) {
            TigerKus.LOGGER.error("Failed to load {}, using the default settings", file, e);
        }
    }

    /** Replaces the settings with those in the file. If the file cannot be read, throws and keeps the current ones. */
    public void load() {
        try {
            // Gson, which comes with the game, accepts the comments in the file.
            Settings loaded = new Gson().fromJson(Files.readString(file), Settings.class);
            loaded.uuids = withoutInvalid(loaded.uuids);
            settings = loaded;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void save() {
        try {
            Files.writeString(file, settings.toJson5());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Set<String> withoutInvalid(Set<String> uuids) {
        Set<String> valid = new LinkedHashSet<>();
        for (String uuid : uuids) {
            try {
                valid.add(UUID.fromString(uuid).toString());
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
