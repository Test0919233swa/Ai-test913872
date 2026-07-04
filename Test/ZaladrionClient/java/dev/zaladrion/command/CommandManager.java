package dev.zaladrion.command;

import dev.zaladrion.Zaladrion;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public final class CommandManager {
    public static final String PREFIX = ".";
    private static final Map<String, CommandHandler> COMMANDS = new LinkedHashMap<>();
    private static boolean initialized;

    private CommandManager() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;

        register("help", (args, source) -> {
            Zaladrion.LOGGER.info("Available commands: help, modules, profile");
            return true;
        });
        register("modules", (args, source) -> {
            Zaladrion.LOGGER.info("Module registry is available through the local protocol endpoint.");
            return true;
        });
        register("profile", (args, source) -> {
            Zaladrion.LOGGER.info("Profile commands are handled by the config manager.");
            return true;
        });
    }

    public static boolean handleCommand(String message) {
        if (!initialized) {
            initialize();
        }

        if (message == null || !message.startsWith(PREFIX)) {
            return false;
        }

        String trimmed = message.trim();
        if (trimmed.isEmpty()) {
            return false;
        }

        String[] parts = trimmed.substring(1).split("\\s+");
        String commandName = parts[0].toLowerCase(Locale.ROOT);
        CommandHandler handler = COMMANDS.get(commandName);
        if (handler == null) {
            return false;
        }

        return handler.handle(parts, "client");
    }

    public static void register(String name, CommandHandler handler) {
        COMMANDS.put(name.toLowerCase(Locale.ROOT), handler);
    }

    @FunctionalInterface
    public interface CommandHandler {
        boolean handle(String[] args, String source);
    }
}
