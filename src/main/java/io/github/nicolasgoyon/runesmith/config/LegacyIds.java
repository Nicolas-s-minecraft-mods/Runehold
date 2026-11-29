package io.github.nicolasgoyon.runesmith.config;

import io.github.nicolasgoyon.runesmith.Runesmith;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The ids of the saved worlds of the mod id {@value #NAMESPACE}. The config file {@code runehold-server.toml} gives
 * the values of the file {@code runesmith-server.toml}. Thus such a world opens with the mod and keeps its options. The
 * mod has no registered objects and no saved data.
 */
public final class LegacyIds {
    /** The namespace of the ids of the saved worlds. */
    public static final String NAMESPACE = "runehold";

    private LegacyIds() {
    }

    /**
     * Copies the config file {@code runehold-<type>.toml} of a folder to {@code runesmith-<type>.toml}. The method
     * does nothing when the file of the mod exists or when the folder has no file {@code runehold-<type>.toml}.
     *
     * @param folder the folder of the config files
     * @param type the type of the config, for example {@code server}
     * @return true if the method copied the file
     * @throws UncheckedIOException if the copy fails
     */
    public static boolean copyConfigFile(Path folder, String type) {
        Path source = folder.resolve(NAMESPACE + "-" + type + ".toml");
        Path target = folder.resolve(Runesmith.MOD_ID + "-" + type + ".toml");
        if (!Files.isRegularFile(source) || Files.exists(target)) {
            return false;
        }
        try {
            Files.copy(source, target);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot copy the config file " + source, e);
        }
        return true;
    }
}
