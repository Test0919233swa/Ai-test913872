package dev.zaladrion.config;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigManagerTest {
    @Test
    void createsProfilesDirectoryWhenInitialized() throws Exception {
        Path tempDir = Files.createTempDirectory("zaladrion-config-test");
        try {
            ConfigManager.initialize(tempDir.toFile());
            assertTrue(Files.isDirectory(tempDir.resolve("zaladrion").resolve("profiles")));
        } finally {
            Files.walk(tempDir)
                .sorted((left, right) -> right.compareTo(left))
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (Exception ignored) {
                    }
                });
        }
    }

    @Test
    void createsAndSwitchesProfiles() throws Exception {
        Path tempDir = Files.createTempDirectory("zaladrion-profile-test");
        try {
            ConfigManager.initialize(tempDir.toFile());
            assertTrue(ConfigManager.createProfile("test-profile"));
            assertTrue(ConfigManager.getProfiles().contains("test-profile"));
            assertTrue(ConfigManager.switchProfile("test-profile"));
            assertTrue(ConfigManager.getActiveProfileName().equals("test-profile"));
        } finally {
            Files.walk(tempDir)
                .sorted((left, right) -> right.compareTo(left))
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (Exception ignored) {
                    }
                });
        }
    }
}
