package dev.zaladrion.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.zaladrion.Zaladrion;
import dev.zaladrion.module.Module;
import dev.zaladrion.module.ModuleManager;
import dev.zaladrion.module.setting.BooleanSetting;
import dev.zaladrion.module.setting.IntSetting;
import dev.zaladrion.module.setting.Setting;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String CONFIG_VERSION = "1";
    private static File configDir;
    private static File profilesDir;
    private static File activeProfileFile;
    private static String activeProfileName = "default";

    public static void initialize(File mcDir) {
        configDir = new File(mcDir, "zaladrion");
        profilesDir = new File(configDir, "profiles");
        ensureDirectory(configDir);
        ensureDirectory(profilesDir);
        activeProfileName = "default";
        activeProfileFile = new File(profilesDir, profileFileName(activeProfileName));
        ensureProfileFile(activeProfileFile);
    }

    public static void save() {
        if (activeProfileFile == null) {
            return;
        }

        JsonObject root = new JsonObject();
        root.addProperty("version", CONFIG_VERSION);
        root.addProperty("profile", activeProfileName);

        JsonObject modules = new JsonObject();
        for (Module module : ModuleManager.getModules()) {
            JsonObject moduleJson = new JsonObject();
            moduleJson.addProperty("enabled", module.isEnabled());
            moduleJson.addProperty("keybind", module.getKeybind());

            JsonObject settings = new JsonObject();
            for (Setting<?> setting : module.getSettings()) {
                Object value = setting.getValue();
                if (value instanceof Boolean booleanValue) {
                    settings.addProperty(setting.getName(), booleanValue);
                } else if (value instanceof Number numberValue) {
                    settings.addProperty(setting.getName(), numberValue);
                } else if (value instanceof String stringValue) {
                    settings.addProperty(setting.getName(), stringValue);
                }
            }

            moduleJson.add("settings", settings);
            modules.add(module.getName(), moduleJson);
        }
        root.add("modules", modules);

        backupExistingProfile();
        try (FileWriter writer = new FileWriter(activeProfileFile)) {
            GSON.toJson(root, writer);
        } catch (IOException exception) {
            Zaladrion.LOGGER.error("Failed to save Zaladrion config", exception);
        }
    }

    public static void load() {
        if (activeProfileFile == null || !activeProfileFile.exists()) {
            save();
            return;
        }

        try (FileReader reader = new FileReader(activeProfileFile)) {
            JsonObject root = GSON.fromJson(reader, JsonObject.class);
            if (root == null || !root.has("modules") || !root.get("modules").isJsonObject()) {
                Zaladrion.LOGGER.warn("Zaladrion config is empty or invalid, keeping defaults");
                return;
            }

            JsonObject modules = root.getAsJsonObject("modules");
            for (Module module : ModuleManager.getModules()) {
                JsonElement moduleElement = modules.get(module.getName());
                if (moduleElement == null || !moduleElement.isJsonObject()) {
                    continue;
                }

                JsonObject moduleJson = moduleElement.getAsJsonObject();
                if (moduleJson.has("keybind")) {
                    module.setKeybind(moduleJson.get("keybind").getAsInt());
                }
                if (moduleJson.has("settings") && moduleJson.get("settings").isJsonObject()) {
                    applySettings(module, moduleJson.getAsJsonObject("settings"));
                }
                if (moduleJson.has("enabled")) {
                    module.setEnabled(moduleJson.get("enabled").getAsBoolean());
                }
            }
        } catch (Exception exception) {
            Zaladrion.LOGGER.error("Failed to load Zaladrion config", exception);
        }
    }

    public static File getConfigDir() {
        return configDir;
    }

    public static File getActiveProfileFile() {
        return activeProfileFile;
    }

    public static String getActiveProfileName() {
        return activeProfileName;
    }

    public static List<String> getProfiles() {
        ensureDirectory(profilesDir);
        List<String> profiles = new ArrayList<>();
        File[] files = profilesDir.listFiles();
        if (files == null) {
            return profiles;
        }

        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".json")) {
                profiles.add(profileNameFromFile(file));
            }
        }

        profiles.sort(String::compareToIgnoreCase);
        if (!profiles.contains("default")) {
            profiles.add(0, "default");
        }
        return profiles;
    }

    public static boolean createProfile(String profileName) {
        String normalizedName = normalizeProfileName(profileName);
        if (normalizedName.isBlank()) {
            return false;
        }

        File profileFile = new File(profilesDir, profileFileName(normalizedName));
        if (profileFile.exists()) {
            return false;
        }

        ensureDirectory(profilesDir);
        try {
            if (!profileFile.createNewFile()) {
                return false;
            }
        } catch (IOException exception) {
            Zaladrion.LOGGER.error("Failed to create Zaladrion profile {}", normalizedName, exception);
            return false;
        }

        activeProfileName = normalizedName;
        activeProfileFile = profileFile;
        save();
        return true;
    }

    public static boolean switchProfile(String profileName) {
        if (profileName == null || profileName.isBlank()) {
            return false;
        }

        String normalizedName = normalizeProfileName(profileName);
        File profileFile = new File(profilesDir, profileFileName(normalizedName));
        ensureDirectory(profilesDir);
        ensureProfileFile(profileFile);

        activeProfileName = normalizedName;
        activeProfileFile = profileFile;
        load();
        return true;
    }

    private static void applySettings(Module module, JsonObject settingsJson) {
        for (Setting<?> setting : module.getSettings()) {
            JsonElement settingElement = settingsJson.get(setting.getName());
            if (settingElement == null || settingElement.isJsonNull()) {
                continue;
            }

            try {
                if (setting instanceof BooleanSetting booleanSetting) {
                    booleanSetting.setValue(settingElement.getAsBoolean());
                } else if (setting instanceof IntSetting intSetting) {
                    intSetting.setValue(settingElement.getAsInt());
                }
            } catch (Exception exception) {
                Zaladrion.LOGGER.warn("Ignoring invalid setting {} for module {}", setting.getName(), module.getName());
            }
        }
    }

    private static String normalizeProfileName(String value) {
        if (value == null) {
            return "default";
        }
        return value.trim().toLowerCase().replace(" ", "-");
    }

    private static String profileFileName(String profileName) {
        return normalizeProfileName(profileName) + ".json";
    }

    private static String profileNameFromFile(File file) {
        String name = file.getName();
        if (name.endsWith(".json")) {
            name = name.substring(0, name.length() - 5);
        }
        return name;
    }

    private static void ensureProfileFile(File profileFile) {
        if (profileFile.exists()) {
            return;
        }
        try {
            if (!profileFile.createNewFile()) {
                Zaladrion.LOGGER.warn("Failed to create profile file {}", profileFile.getAbsolutePath());
            }
        } catch (IOException exception) {
            Zaladrion.LOGGER.error("Failed to create profile file {}", profileFile.getAbsolutePath(), exception);
        }
    }

    private static void backupExistingProfile() {
        if (!activeProfileFile.exists()) {
            return;
        }

        File backupDir = new File(configDir, "backups");
        ensureDirectory(backupDir);
        File backup = new File(backupDir, profileFileName(activeProfileName) + ".bak");
        try {
            Files.copy(activeProfileFile.toPath(), backup.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            Zaladrion.LOGGER.warn("Failed to back up Zaladrion config", exception);
        }
    }

    private static void ensureDirectory(File directory) {
        if (!directory.exists() && !directory.mkdirs()) {
            Zaladrion.LOGGER.warn("Failed to create directory {}", directory.getAbsolutePath());
        }
    }
}
