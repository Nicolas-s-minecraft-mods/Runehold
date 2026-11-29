package io.github.nicolasgoyon.runesmith.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LegacyIdsTest {
    private static final String CONFIG = "[blockedEnchantments]\nenchantments = [\"minecraft:mending\"]\n";

    @Test
    void copyConfigFileCopiesTheFileOfTheSavedWorld(@TempDir Path folder) throws IOException {
        Files.writeString(folder.resolve("runehold-server.toml"), CONFIG);
        assertTrue(LegacyIds.copyConfigFile(folder, "server"));
        assertEquals(CONFIG, Files.readString(folder.resolve("runesmith-server.toml")));
        assertTrue(Files.exists(folder.resolve("runehold-server.toml")));
    }

    @Test
    void copyConfigFileKeepsAnExistingFile(@TempDir Path folder) throws IOException {
        Files.writeString(folder.resolve("runehold-client.toml"), "old");
        Files.writeString(folder.resolve("runesmith-client.toml"), "new");
        assertFalse(LegacyIds.copyConfigFile(folder, "client"));
        assertEquals("new", Files.readString(folder.resolve("runesmith-client.toml")));
    }

    @Test
    void copyConfigFileDoesNothingWithNoFile(@TempDir Path folder) {
        assertFalse(LegacyIds.copyConfigFile(folder, "server"));
        assertFalse(Files.exists(folder.resolve("runesmith-server.toml")));
    }
}
